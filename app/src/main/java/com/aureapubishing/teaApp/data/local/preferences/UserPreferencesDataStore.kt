
package com.aureapubishing.teaApp.data.local.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.userPreferencesDataStore by preferencesDataStore(
    name = "user_preferences"
)

@Singleton
class UserPreferencesDataStore @Inject constructor(
    @ApplicationContext context: Context
) {

    private val dataStore = context.userPreferencesDataStore

    // Recuperación de los beneficios
    val selectedBenefits: Flow<Set<String>> =
        dataStore.data.map { preferences ->
            preferences[SELECTED_BENEFITS] ?: emptySet()
        }

    // Recuperación las notas de cata
    val selectedTastingNotes: Flow<Set<String>> =
        dataStore.data.map { preferences ->
            preferences[SELECTED_TASTING_NOTES] ?: emptySet()
        }

    // Beneficios
    suspend fun saveSelectedBenefits(codes: Set<String>) {
        dataStore.edit { preferences ->
            preferences[SELECTED_BENEFITS] = codes
        }
    }

    // Notas de cata
    suspend fun saveSelectedTastingNotes(codes: Set<String>) {
        dataStore.edit { preferences ->
            preferences[SELECTED_TASTING_NOTES] = codes
        }
    }

    companion object {
        private val SELECTED_BENEFITS =
            stringSetPreferencesKey("selected_benefits")

        private val SELECTED_TASTING_NOTES =
            stringSetPreferencesKey("selected_tasting_notes")
    }
}
