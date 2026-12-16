package com.aureapubishing.teaApp.data.di

import android.content.Context
import androidx.room.Room
import com.aureapubishing.teaApp.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.aureapubishing.teaApp.data.local.dao.*
import com.aureapubishing.teaApp.data.local.dao.infusion.*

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
            .addMigrations(
                AppDatabase.MIGRATION_1_2,
                AppDatabase.MIGRATION_2_3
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

    @Provides
    fun provideTeaTypeDao(database: AppDatabase): TeaTypeDao {
        return database.teaTypeDao()
    }

    @Provides
    fun provideTeaDao(database: AppDatabase): TeaDao {
        return database.teaDao()
    }

    @Provides
    fun providePreparationDao(database: AppDatabase): PreparationDao {
        return database.preparationDao()
    }

    @Provides
    fun providePreparationToolDao(database: AppDatabase): PreparationToolDao {
        return database.preparationToolDao()
    }

    @Provides
    fun provideTeaStoreListingDao(database: AppDatabase): TeaStoreListingDao {
        return database.teaStoreListingDao()
    }
    @Provides
    fun provideTeaBenefitDao(database: AppDatabase): TeaBenefitDao {
        return database.teaBenefitDao()
    }

    @Provides
    fun provideTeaTastingNoteDao(database: AppDatabase): TeaTastingNoteDao {
        return database.teaTastingNoteDao()
    }

    @Provides
    fun providePreparationToolCrossRefDao(
        database: AppDatabase
    ): PreparationToolCrossRefDao {
        return database.preparationToolCrossRefDao()
    }

    // DAO de infusiones
    @Provides
    fun provideInfusionDao(database: AppDatabase): InfusionDao {
        return database.infusionDao()
    }

    @Provides
    fun provideInfusionBenefitDao(database: AppDatabase): InfusionBenefitDao {
        return database.infusionBenefitDao()
    }

    @Provides
    fun provideInfusionTastingNoteDao(
        database: AppDatabase
    ): InfusionTastingNoteDao {
        return database.infusionTastingNoteDao()
    }

    @Provides
    fun provideInfusionPreparationDao(
        database: AppDatabase
    ): InfusionPreparationDao {
        return database.infusionPreparationDao()
    }

    @Provides
    fun provideInfusionStoreListingDao(
        database: AppDatabase
    ): InfusionStoreListingDao {
        return database.infusionStoreListingDao()
    }
}
