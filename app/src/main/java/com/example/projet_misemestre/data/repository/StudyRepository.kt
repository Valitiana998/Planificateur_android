
package com.example.projet_misemestre.data.repository

import com.example.projet_misemestre.data.local.dao.SubjectDao
import com.example.projet_misemestre.data.local.dao.StudyTaskDao
import com.example.projet_misemestre.data.local.entity.SubjectEntity
import com.example.projet_misemestre.data.local.entity.StudyTaskEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StudyRepository @Inject constructor(
    private val subjectDao: SubjectDao,
    private val studyTaskDao: StudyTaskDao
) {

    // -------------------------------
    // Gestion des matières
    // -------------------------------

    fun getAllSubjects(): Flow<List<SubjectEntity>> {
        return subjectDao.getAllSubjects()
    }

    suspend fun insertSubject(subject: SubjectEntity) {
        subjectDao.insertSubject(subject)
    }

    suspend fun updateSubject(subject: SubjectEntity) {
        subjectDao.updateSubject(subject)
    }

    suspend fun deleteSubject(subject: SubjectEntity) {
        subjectDao.deleteSubject(subject)
    }

    // -------------------------------
    // Gestion des tâches
    // -------------------------------

    fun getAllTasks(): Flow<List<StudyTaskEntity>> {
        return studyTaskDao.getAllTasks()
    }

    fun getTasksBySubject(subjectId: Int): Flow<List<StudyTaskEntity>> {
        return studyTaskDao.getTasksBySubject(subjectId)
    }

    fun getPendingTasks(): Flow<List<StudyTaskEntity>> {
        return studyTaskDao.getPendingTasks()
    }

    fun getCompletedTasksCount(): Flow<Int> {
        return studyTaskDao.getCompletedTasksCount()
    }

    suspend fun insertTask(task: StudyTaskEntity) {
        studyTaskDao.insertTask(task)
    }

    suspend fun updateTask(task: StudyTaskEntity) {
        studyTaskDao.updateTask(task)
    }

    suspend fun deleteTask(task: StudyTaskEntity) {
        studyTaskDao.deleteTask(task)
    }

    suspend fun updateTaskStatus(taskId: Int, completed: Boolean) {
        studyTaskDao.updateTaskStatus(taskId, completed)
    }
}
