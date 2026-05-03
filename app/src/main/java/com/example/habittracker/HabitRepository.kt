package com.example.habittracker
    import com.example.habittracker.data.Habit
    import com.google.firebase.firestore.FirebaseFirestore

    class HabitRepository {

        private val db = FirebaseFirestore.getInstance()
        private val habitsRef = db.collection("habits")

        // 🔹 Add habit to Firebase
        fun addHabit(habit: Habit) {
            habitsRef.add(habit)
        }

        // 🔹 Listen for real-time updates
        fun getHabits(onResult: (List<Habit>) -> Unit) {
            habitsRef.addSnapshotListener { snapshot, _ ->
                val habits = snapshot?.documents?.mapNotNull {
                    it.toObject(Habit::class.java)?.copy(id = it.id)
                } ?: emptyList()

                onResult(habits)
            }
        }

        // 🔹 Update habit (toggle done / streak etc.)
        fun updateHabit(habit: Habit) {
            habitsRef.document(habit.id).set(habit)
        }
    }