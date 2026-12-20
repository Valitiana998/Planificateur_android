
package com.example.projet_misemestre.di

import android.content.Context
import androidx.room.Room
import com.example.projet_misemestre.data.local.dao.SubjectDao
import com.example.projet_misemestre.data.local.dao.StudyTaskDao
import com.example.projet_misemestre.data.local.database.StudyPlannerDatabase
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
    fun provideDatabase(
        @ApplicationContext context: Context
    ): StudyPlannerDatabase {
        return Room.databaseBuilder(
            context,
            StudyPlannerDatabase::class.java,
            "study_planner_database"
        ).build()
    }

    @Provides
    fun provideSubjectDao(
        database: StudyPlannerDatabase
    ): SubjectDao {
        return database.subjectDao()
    }

    @Provides
    fun provideStudyTaskDao(
        database: StudyPlannerDatabase
    ): StudyTaskDao {
        return database.studyTaskDao()
    }
}
