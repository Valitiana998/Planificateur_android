package com.example.projet_misemestre.data.local.entity



import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "study_tasks",
    foreignKeys = [
        ForeignKey(
            entity = SubjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["subjectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["subjectId"])]
)
data class StudyTaskEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val subjectId: Int,

    val title: String,

    val description: String = "",

    val dueDate: Long,

    val durationMinutes: Int = 60,

    val isCompleted: Boolean = false,

    val createdAt: Long = System.currentTimeMillis()
)
