package com.aureapubishing.teaApp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.aureapubishing.teaApp.data.local.entity.*
import com.aureapubishing.teaApp.data.local.dao.*

@Database(
    entities = [
        BenefitEntity::class,
        TastingNoteEntity::class,
        TeaTypeEntity::class,
        TeaEntity::class,
        TeaBenefitCrossRef::class,
        TeaTastingNoteCrossRef::class,
        PreparationEntity::class,
        PreparationToolEntity::class,
        PreparationToolCrossRef::class,
        TeaStoreListingEntity::class
    ],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun benefitDao(): BenefitDao

    abstract fun tastingNoteDao(): TastingNoteDao

    abstract fun teaTypeDao(): TeaTypeDao

    abstract fun teaDao(): TeaDao

    abstract fun preparationDao(): PreparationDao

    abstract fun preparationToolDao(): PreparationToolDao

    abstract fun teaBenefitDao(): TeaBenefitDao

    abstract fun teaTastingNoteDao(): TeaTastingNoteDao

    abstract fun preparationToolCrossRefDao(): PreparationToolCrossRefDao

    abstract fun teaStoreListingDao(): TeaStoreListingDao
    companion object {

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {

                // Tipos de té
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS tea_types (
                        id INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        description TEXT,
                        PRIMARY KEY(id)
                    )
                """)

                // Tés
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS teas (
                        id INTEGER NOT NULL,
                        teaTypeId INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        description TEXT NOT NULL,
                        PRIMARY KEY(id),
                        FOREIGN KEY(teaTypeId)
                            REFERENCES tea_types(id)
                            ON UPDATE NO ACTION
                            ON DELETE RESTRICT
                    )
                """)

                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_teas_teaTypeId ON teas(teaTypeId)"
                )
                db.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS index_teas_name ON teas(name)"
                )

                // Relación té-beneficio
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS tea_benefits (
                        teaId INTEGER NOT NULL,
                        benefitCode TEXT NOT NULL,
                        PRIMARY KEY(teaId, benefitCode),
                        FOREIGN KEY(teaId)
                            REFERENCES teas(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE,
                        FOREIGN KEY(benefitCode)
                            REFERENCES benefits(code)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE
                    )
                """)

                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_tea_benefits_benefitCode ON tea_benefits(benefitCode)"
                )

                // Relación té-nota de cata
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS tea_tasting_notes (
                        teaId INTEGER NOT NULL,
                        tastingNoteCode TEXT NOT NULL,
                        PRIMARY KEY(teaId, tastingNoteCode),
                        FOREIGN KEY(teaId)
                            REFERENCES teas(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE,
                        FOREIGN KEY(tastingNoteCode)
                            REFERENCES tasting_notes(code)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE
                    )
                """)

                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_tea_tasting_notes_tastingNoteCode ON tea_tasting_notes(tastingNoteCode)"
                )

                // Preparaciones
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS preparations (
                        id INTEGER NOT NULL,
                        teaId INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        method TEXT,
                        temperature TEXT NOT NULL,
                        time TEXT NOT NULL,
                        quantity TEXT NOT NULL,
                        instructions TEXT,
                        isPrimary INTEGER NOT NULL,
                        PRIMARY KEY(id),
                        FOREIGN KEY(teaId)
                            REFERENCES teas(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE
                    )
                """)

                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_preparations_teaId ON preparations(teaId)"
                )

                // Herramientas de preparación
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS preparation_tools (
                        id INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        description TEXT,
                        PRIMARY KEY(id)
                    )
                """)

                db.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS index_preparation_tools_name ON preparation_tools(name)"
                )

                // Relación preparación-herramienta
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS preparation_tool_links (
                        preparationId INTEGER NOT NULL,
                        toolId INTEGER NOT NULL,
                        PRIMARY KEY(preparationId, toolId),
                        FOREIGN KEY(preparationId)
                            REFERENCES preparations(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE,
                        FOREIGN KEY(toolId)
                            REFERENCES preparation_tools(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE
                    )
                """)

                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_preparation_tool_links_toolId ON preparation_tool_links(toolId)"
                )

                // Tiendas y ofertas de productos
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS tea_store_listings (
                        id INTEGER NOT NULL,
                        teaId INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        websiteUrl TEXT NOT NULL,
                        productUrl TEXT NOT NULL,
                        price TEXT,
                        currency TEXT,
                        checkedAt TEXT,
                        PRIMARY KEY(id),
                        FOREIGN KEY(teaId)
                            REFERENCES teas(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE
                    )
                """)

                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_tea_store_listings_teaId ON tea_store_listings(teaId)"
                )
            }
        }

        val CALLBACK = object : RoomDatabase.Callback() {

            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)

                CatalogSeed.benefits.forEach { benefit ->
                    db.execSQL(
                        """
                        INSERT INTO benefits (code, serverId, label)
                        VALUES (?, ?, ?)
                        """.trimIndent(),
                        arrayOf(
                            benefit.code,
                            benefit.serverId,
                            benefit.label
                        )
                    )
                }

                CatalogSeed.tastingNotes.forEach { note ->
                    db.execSQL(
                        """
                        INSERT INTO tasting_notes (code, serverId, label)
                        VALUES (?, ?, ?)
                        """.trimIndent(),
                        arrayOf(
                            note.code,
                            note.serverId,
                            note.label
                        )
                    )
                }
            }
        }
    }
}
