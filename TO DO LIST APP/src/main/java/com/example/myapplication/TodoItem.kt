package com.example.myapplication

import java.util.UUID
import java.util.Calendar

data class TodoItem(
    val id: String = UUID.randomUUID().toString(),
    val task: String,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val targetHour: Int = Calendar.getInstance().get(Calendar.HOUR_OF_DAY),
    val targetMinute: Int = Calendar.getInstance().get(Calendar.MINUTE)
)
