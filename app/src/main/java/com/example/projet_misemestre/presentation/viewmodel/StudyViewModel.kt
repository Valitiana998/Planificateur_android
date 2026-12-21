
package com.example.projet_misemestre.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projet_misemestre.data.local.entity.SubjectEntity
import com.example.projet_misemestre.data.repository.StudyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubjectViewModel @Inject constructor(
    private val repository: StudyRepository
) : ViewModel() {

    // Liste observable des matières
    val subjects: StateFlow<List<SubjectEntity>> =
        repository.getAllSubjects().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Ajouter une matière
    fun addSubject(
        name: String,
        description: String = "",
        color: Long = 0xFF2196F3
    ) {
        if (name.isBlank()) return

        viewModelScope.launch {
            repository.insertSubject(
                SubjectEntity(
                    name = name.trim(),
                    description = description.trim(),
                    color = color
                )
            )
        }
    }

    // Modifier une matière
    fun updateSubject(subject: SubjectEntity) {
        if (subject.name.isBlank()) return

        viewModelScope.launch {
            repository.updateSubject(
                subject.copy(
                    name = subject.name.trim(),
                    description = subject.description.trim()
                )
            )
        }
    }

    // Supprimer une matière
    fun deleteSubject(subject: SubjectEntity) {
        viewModelScope.launch {
            repository.deleteSubject(subject)
        }
    }
}
