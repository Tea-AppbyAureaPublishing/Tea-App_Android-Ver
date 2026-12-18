package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateRequestDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaPreparationRequestDto
import com.aureapubishing.teaApp.domain.model.PersonalTeaOption
import com.aureapubishing.teaApp.domain.model.PersonalTeaType
import com.aureapubishing.teaApp.domain.repository.PersonalTeaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

data class PersonalTeaPreparationForm(
    val name: String = "",
    val method: String = "",
    val temperature: String = "",
    val time: String = "",
    val quantity: String = "",
    val instructions: String = ""
)

data class PersonalTeaFormState(
    val name: String = "",
    val type: PersonalTeaType? = null,
    val description: String = "",
    val benefits: List<PersonalTeaOption> = emptyList(),
    val tastingNotes: List<PersonalTeaOption> = emptyList(),
    val selectedBenefitIds: Set<Int> = emptySet(),
    val selectedTastingNoteIds: Set<Int> = emptySet(),

    val isPreparationExpanded: Boolean = false,
    val preparationDraft: PersonalTeaPreparationForm = PersonalTeaPreparationForm(),
    val preparations: List<PersonalTeaPreparationForm> = emptyList(),

    val isLoadingOptions: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val saved: Boolean = false
)

@HiltViewModel
class PersonalTeaViewModel @Inject constructor(
    private val repository: PersonalTeaRepository
) : ViewModel() {
    private val _state = MutableStateFlow(PersonalTeaFormState())
    val state: StateFlow<PersonalTeaFormState> = _state.asStateFlow()

    init { loadOptions() }

    fun updateName(value: String) { _state.value = _state.value.copy(name = value, error = null) }
    fun updateType(value: PersonalTeaType) { _state.value = _state.value.copy(type = value, error = null) }
    fun updateDescription(value: String) { _state.value = _state.value.copy(description = value) }
    fun toggleBenefit(id: Int) {
        val current = _state.value.selectedBenefitIds
        _state.value = _state.value.copy(selectedBenefitIds = if (id in current) current - id else current + id)
    }
    fun toggleTastingNote(id: Int) {
        val current = _state.value.selectedTastingNoteIds
        _state.value = _state.value.copy(selectedTastingNoteIds = if (id in current) current - id else current + id)
    }

    fun togglePreparationExpanded() {
        _state.value = _state.value.copy(
            isPreparationExpanded = !_state.value.isPreparationExpanded
        )
    }

    fun updatePreparationName(value: String) {
        _state.value = _state.value.copy(
            preparationDraft = _state.value.preparationDraft.copy(name = value)
        )
    }

    fun updatePreparationMethod(value: String) {
        _state.value = _state.value.copy(
            preparationDraft = _state.value.preparationDraft.copy(method = value)
        )
    }

    fun updatePreparationTemperature(value: String) {
        _state.value = _state.value.copy(
            preparationDraft = _state.value.preparationDraft.copy(temperature = value)
        )
    }

    fun updatePreparationTime(value: String) {
        _state.value = _state.value.copy(
            preparationDraft = _state.value.preparationDraft.copy(time = value)
        )
    }

    fun updatePreparationQuantity(value: String) {
        _state.value = _state.value.copy(
            preparationDraft = _state.value.preparationDraft.copy(quantity = value)
        )
    }

    fun updatePreparationInstructions(value: String) {
        _state.value = _state.value.copy(
            preparationDraft = _state.value.preparationDraft.copy(instructions = value)
        )
    }

    fun addPreparation() {
        val current = _state.value
        val draft = current.preparationDraft

        val hasContent = listOf(
            draft.method,
            draft.temperature,
            draft.time,
            draft.quantity,
            draft.instructions
        ).any { it.isNotBlank() }

        if (!hasContent) {
            _state.value = current.copy(
                error = "Introduce al menos un dato de preparación."
            )
            return
        }

        val preparation = draft.copy(
            name = draft.name.trim().ifBlank {
                "Preparación ${current.preparations.size + 1}"
            }
        )

        _state.value = current.copy(
            preparations = current.preparations + preparation,
            preparationDraft = PersonalTeaPreparationForm(),
            isPreparationExpanded = false,
            error = null
        )
    }

    fun removePreparation(index: Int) {
        val current = _state.value

        _state.value = current.copy(
            preparations = current.preparations.filterIndexed { i, _ -> i != index }
        )
    }

    private fun loadOptions() = viewModelScope.launch {
        _state.value = _state.value.copy(isLoadingOptions = true)
        try {
            val benefits = repository.getBenefits()
            val notes = repository.getTastingNotes()
            _state.value = _state.value.copy(benefits = benefits, tastingNotes = notes, isLoadingOptions = false)
        } catch (e: Exception) {
            _state.value = _state.value.copy(isLoadingOptions = false, error = messageFor(e))
        }
    }

    fun save() = viewModelScope.launch {
        val current = _state.value
        if (current.name.isBlank()) {
            _state.value = current.copy(error = "Introduce el nombre.")
            return@launch
        }
        val type = current.type
        if (type == null) {
            _state.value = current.copy(error = "Selecciona si es un té o una infusión.")
            return@launch
        }
        _state.value = current.copy(isSaving = true, error = null)
        try {
            repository.create(
                PersonalTeaCreateRequestDto(
                    name = current.name.trim(),
                    type = type.apiValue,
                    description = current.description.trim().ifBlank { null },
                    benefitIds = current.selectedBenefitIds.toList(),
                    tastingNoteIds = current.selectedTastingNoteIds.toList(),
                    preparations = current.preparations.map { preparation ->
                        PersonalTeaPreparationRequestDto(
                            name = preparation.name,
                            method = preparation.method.trim().ifBlank { null },
                            temperature = preparation.temperature.trim().ifBlank { null },
                            time = preparation.time.trim().ifBlank { null },
                            quantity = preparation.quantity.trim().ifBlank { null },
                            instructions = preparation.instructions.trim().ifBlank { null }
                        )
                    }
                )
            )
            _state.value = _state.value.copy(isSaving = false, saved = true)
        } catch (e: Exception) {
            _state.value = _state.value.copy(isSaving = false, error = messageFor(e))
        }
    }

    private fun messageFor(error: Exception): String = when (error) {
        is HttpException -> when (error.code()) {
            401 -> "Tu sesión ha caducado. Inicia sesión de nuevo."
            409 -> "Ya tienes un registro con ese nombre."
            400 -> "Revisa los datos introducidos."
            else -> "Error del servidor (${error.code()})."
        }
        is IOException -> "No se pudo conectar con el servidor."
        else -> error.message ?: "No se ha podido completar la operación."
    }
}
