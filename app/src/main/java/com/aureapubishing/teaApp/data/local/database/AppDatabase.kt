package com.aureapubishing.teaApp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.aureapubishing.teaApp.data.local.dao.BenefitDao
import com.aureapubishing.teaApp.data.local.dao.TastingNoteDao
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity

@Database(
    entities = [
        BenefitEntity::class,
        TastingNoteEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun benefitDao(): BenefitDao

    abstract fun tastingNoteDao(): TastingNoteDao

    companion object {

        val CALLBACK = object : RoomDatabase.Callback() {

            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)

                CatalogSeed.benefits.forEach { benefit ->
                    db.execSQL(
                        """
                        INSERT INTO benefits (code, serverId, label)
                        VALUES (?, ?, ?)
                        """.trimIndent(),
                        arrayOf(benefit.code, benefit.serverId, benefit.label)
                    )
                }

                CatalogSeed.tastingNotes.forEach { note ->
                    db.execSQL(
                        """
                        INSERT INTO tasting_notes (code, serverId, label)
                        VALUES (?, ?, ?)
                        """.trimIndent(),
                        arrayOf(note.code, note.serverId, note.label)
                    )
                }
            }
        }
    }
}
