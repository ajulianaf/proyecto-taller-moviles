package com.studybuddy.domain.model

data class Task(
    val id: Int = 0,
    val subjectId: Int,
    val title: String,
    val description: String?,
    val dueDate: Long,
    val isCompleted: Boolean,
    val priority: Int
)