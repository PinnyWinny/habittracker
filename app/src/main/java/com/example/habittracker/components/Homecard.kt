package com.example.habittracker.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.habittracker.data.Habit
@Composable
fun HabitCard(
    habit: Habit,
    onClick: () -> Unit
) {

    val backgroundColor =
        if (habit.isCompleted)
            Color(0xFFE8F5E9)
        else
            Color.White

    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // 🔹 Icon circle
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .background(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("🔥")
            }

            Spacer(modifier = Modifier.width(12.dp))

            // 🔹 Text
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = habit.name,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "🔥 ${habit.streak} day streak",
                    color = Color.Gray
                )
            }

            // 🔹 Button
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        if (habit.isCompleted)
                            Color.Gray
                        else
                            MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (habit.isCompleted) "Done ✔" else "Done")
            }
        }
    }
}