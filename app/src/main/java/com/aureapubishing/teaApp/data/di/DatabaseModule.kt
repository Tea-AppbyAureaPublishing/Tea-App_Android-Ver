package com.aureapubishing.teaApp.data.di

import android.content.Context
import androidx.room.Room
import com.aureapubishing.teaApp.data.local.dao.BenefitDao
import com.aureapubishing.teaApp.data.local.dao.TastingNoteDao
import com.aureapubishing.teaApp.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "tea_app_database"
        )
            .addCallback(AppDatabase.CALLBACK)
            .build()
    }

    @Provides
    fun provideBenefitDao(
        database: AppDatabase
    ): BenefitDao {
        return database.benefitDao()
    }

    @Provides
    fun provideTastingNoteDao(
        database: AppDatabase
    ): TastingNoteDao {
        return database.tastingNoteDao()
    }
}
