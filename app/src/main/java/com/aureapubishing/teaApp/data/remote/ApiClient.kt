package com.aureapubishing.teaApp.data.remote

import android.annotation.SuppressLint
import android.content.Context
import androidx.core.content.edit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import java.io.IOException
import java.net.Inet4Address
import java.net.NetworkInterface
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

@SuppressLint("StaticFieldLeak")
object ApiClient {

    private lateinit var ctx: Context
    fun init(c: Context) { ctx = c.applicationContext }

    private val prefs get() = ctx.getSharedPreferences("api", Context.MODE_PRIVATE)

    @Volatile private var host: String? = null
    @Volatile private var scanned = ""

    private val probe = OkHttpClient.Builder().connectTimeout(600, TimeUnit.MILLISECONDS).build()

    private fun alive(h: String) = try {
        val req = Request.Builder().url("http://$h:3000/api/infusions?page=1&limit=1").build()
        probe.newCall(req).execute().use { true }
    } catch (_: Exception) { false }

    @Synchronized
    private fun find(): String? {
        // 1) La IP guardada de la última vez
        prefs.getString("host", null)?.let { if (alive(it)) return it }

        // 2) Buscar en todas las redes del móvil
        val prefixes = NetworkInterface.getNetworkInterfaces().toList()
            .flatMap { it.inetAddresses.toList() }
            .filterIsInstance<Inet4Address>()
            .filter { it.isSiteLocalAddress }
            .flatMap { ip ->
                val (a, b, c) = ip.hostAddress!!.split('.')
                listOf(c.toInt() - 1, c.toInt(), c.toInt() + 1)
                    .filter { it in 0..255 }
                    .map { "$a.$b.$it" }
            }
            .distinct()
        scanned = prefixes.joinToString()

        val hosts = listOf("10.0.2.2", "localhost") +
                prefixes.flatMap { p -> (1..254).map { "$p.$it" } }

        val pool = Executors.newFixedThreadPool(64)
        val found = try {
            pool.invokeAny(hosts.map { h -> Callable { if (alive(h)) h else throw IOException() } })
        } catch (_: Exception) { null } finally { pool.shutdownNow() }

        // 3) Guardar la nueva IP para la próxima vez
        found?.let { prefs.edit { putString("host", it) } }
        return found
    }

    private val client = OkHttpClient.Builder().addInterceptor { chain ->
        val h = host ?: find().also { host = it }
        ?: throw IOException("Servidor no encontrado. Redes buscadas: $scanned")
        val req = chain.request()
        try {
            chain.proceed(req.newBuilder().url(req.url.newBuilder().host(h).build()).build())
        } catch (e: IOException) { host = null; throw e }
    }.build()

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    private val retrofit = Retrofit.Builder()
        .baseUrl("http://localhost:3000/") // de relleno, el interceptor pone la IP real
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}