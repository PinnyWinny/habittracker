package com.example.habittracker.models

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.habittracker.data.Habit

class HabitViewModel : ViewModel() {

    private val _habits = mutableStateListOf<Habit>()
    val habits: List<Habit> = _habits

    // 🔹 TEMP DATA (for testing UI)
    init {
        addHabit("Drink Water")
        addHabit("Exercise")
    }

    fun addHabit(name: String) {
        println("ADDING HABIT: $name") // debug
        if (name.isNotBlank()) {
            _habits.add(
                Habit(
                    name = name,
                    streak = 0,
                    isCompleted = false
                )
            )
        }
    }

    fun toggleHabit(habit: Habit) {
        val index = _habits.indexOf(habit)

        if (index != -1) {
            val updatedHabit = habit.copy(
                isCompleted = !habit.isCompleted,
                streak = if (!habit.isCompleted)
                    habit.streak + 1
                else
                    habit.streak
            )

            _habits[index] = updatedHabit
        }
    }
}