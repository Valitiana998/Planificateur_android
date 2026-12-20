
package com.example.projet_misemestre.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projet_misemestre.data.local.dao.SubjectDao
import com.example.projet_misemestre.data.local.dao.StudyTaskDao
import com.example.projet_misemestre.data.local.entity.SubjectEntity
import com.example.projet_misemestre.data.local.entity.StudyTaskEntity

@Database(
    entities = [
        SubjectEntity::class,
        StudyTaskEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class StudyPlannerDatabase : RoomDatabase() {

    abstract fun subjectDao(): SubjectDao

    abstract fun studyTaskDao(): StudyTaskDao
}
