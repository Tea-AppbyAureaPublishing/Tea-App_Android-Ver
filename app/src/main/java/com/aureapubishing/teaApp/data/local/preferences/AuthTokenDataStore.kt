package com.aureapubishing.teaApp.data.local.preferences

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.inject.Inject
import javax.inject.Singleton

private val Context.authDataStore by preferencesDataStore(
    name = "auth_secure_preferences"
)

@Singleton
class AuthTokenDataStore @Inject constructor(
    @ApplicationContext context: Context
) {
    private val dataStore = context.authDataStore

    val token: Flow<String?> = dataStore.data.map { preferences ->
        val encrypted = preferences[TOKEN_KEY] ?: return@map null
        val iv = preferences[IV_KEY] ?: return@map null

        decrypt(encrypted, iv)
    }

    suspend fun getToken(): String? = token.first()

    suspend fun saveToken(value: String) {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())

        val encrypted = cipher.doFinal(value.toByteArray(Charsets.UTF_8))

        dataStore.edit { preferences ->
            preferences[TOKEN_KEY] =
                Base64.encodeToString(encrypted, Base64.NO_WRAP)
            preferences[IV_KEY] =
                Base64.encodeToString(cipher.iv, Base64.NO_WRAP)
        }
    }

    suspend fun clearToken() {
        dataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
            preferences.remove(IV_KEY)
        }
    }

    private fun decrypt(
        encrypted: String,
        iv: String
    ): String {
        val cipher = Cipher.getInstance(TRANSFORMATION)

        val spec = GCMParameterSpec(
            128,
            Base64.decode(iv, Base64.NO_WRAP)
        )

        cipher.init(
            Cipher.DECRYPT_MODE,
            getOrCreateKey(),
            spec
        )

        val decrypted = cipher.doFinal(
            Base64.decode(encrypted, Base64.NO_WRAP)
        )

        return String(decrypted, Charsets.UTF_8)
    }

    private fun getOrCreateKey(): SecretKey {
        val keyStore = KeyStore.getInstance("AndroidKeyStore")
        keyStore.load(null)

        val existingKey = keyStore.getKey(KEY_ALIAS, null)

        if (existingKey is SecretKey) {
            return existingKey
        }

        val generator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            "AndroidKeyStore"
        )

        val spec = KeyGenParameterSpec.Builder(
            KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or
                    KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(
                KeyProperties.ENCRYPTION_PADDING_NONE
            )
            .setRandomizedEncryptionRequired(true)
            .build()

        generator.init(spec)
        return generator.generateKey()
    }

    companion object {
        private const val KEY_ALIAS = "tea_app_auth_key"
        private const val TRANSFORMATION = "AES/GCM/NoPadding"

        private val TOKEN_KEY =
            stringPreferencesKey("encrypted_jwt")

        private val IV_KEY =
            stringPreferencesKey("jwt_iv")
    }
}
