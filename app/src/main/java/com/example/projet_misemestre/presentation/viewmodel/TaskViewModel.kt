
package com.example.projet_misemestre.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projet_misemestre.data.local.entity.StudyTaskEntity
import com.example.projet_misemestre.data.repository.StudyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: StudyRepository
) : ViewModel() {

    // Toutes les tâches
    val tasks: StateFlow<List<StudyTaskEntity>> =
        repository.getAllTasks().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Tâches non terminées
    val pendingTasks: StateFlow<List<StudyTaskEntity>> =
        repository.getPendingTasks().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Nombre de tâches terminées
    val completedTasksCount: StateFlow<Int> =
        repository.getCompletedTasksCount().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // Ajouter une tâche
    fun addTask(
        subjectId: Int,
        title: String,
        description: String = "",
        dueDate: Long,
        durationMinutes: Int = 60
    ) {
        if (title.isBlank()) return
        if (subjectId <= 0) return
        if (durationMinutes <= 0) return

        viewModelScope.launch {
            repository.insertTask(
                StudyTaskEntity(
                    subjectId = subjectId,
                    title = title.trim(),
                    description = description.trim(),
                    dueDate = dueDate,
                    durationMinutes = durationMinutes
                )
            )
        }
    }

    // Modifier une tâche
    fun updateTask(task: StudyTaskEntity) {
        if (task.title.isBlank()) return

        viewModelScope.launch {
            repository.updateTask(
                task.copy(
                    title = task.title.trim(),
                    description = task.description.trim()
                )
            )
        }
    }

    // Supprimer une tâche
    fun deleteTask(task: StudyTaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    // Marquer une tâche comme terminée ou non terminée
    fun updateTaskStatus(taskId: Int, completed: Boolean) {
        viewModelScope.launch {
            repository.updateTaskStatus(taskId, completed)
        }
    }
}
