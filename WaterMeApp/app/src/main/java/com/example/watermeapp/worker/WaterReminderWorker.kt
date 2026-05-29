package com.example.watermeapp.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class WaterReminderWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    // Головна функція, яка виконується у фоні
    override suspend fun doWork(): Result {
        val plantName = inputData.getString("plant_name") ?: "Квітка"

        Log.d("WaterReminderWorker", "Фонове завдання запущено: Час полити $plantName!")

        return try {
            // Симулюємо якусь роботу у фоні (наприклад, затримка в 2 секунди)
            delay(2000)

            Log.d("WaterReminderWorker", "Фонове завдання успішно завершено.")
            Result.success() // Кажемо системі, що все пройшло успішно
        } catch (e: Exception) {
            Log.e("WaterReminderWorker", "Помилка виконання фонового завдання", e)
            Result.failure() // Кажемо, що сталася помилка
        }
    }
}
