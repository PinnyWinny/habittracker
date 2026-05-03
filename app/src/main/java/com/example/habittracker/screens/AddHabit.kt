package com.example.habittracker.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.habittracker.models.HabitViewModel

@Composable
fun AddHabitScreen(navController: NavController,
                   viewModel: HabitViewModel){

    var habitName by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Add Habit")

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = habitName,
            onValueChange = { habitName = it },
            label = { Text("Habit Name") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                println("BUTTON CLICKED") // debug
                viewModel.addHabit(habitName)
                navController.popBackStack()
            }
        ) {
            Text("Save Habit")
        }
    }
}