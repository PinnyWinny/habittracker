package com.example.habittracker.data

data class Habit(
    val id: String = "",
    val name: String = "",
    val streak: Int = 0,
    val isCompleted: Boolean = false
)