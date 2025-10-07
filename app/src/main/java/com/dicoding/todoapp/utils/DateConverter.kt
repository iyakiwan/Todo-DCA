package com.dicoding.todoapp.utils

import java.text.SimpleDateFormat
import java.util.*

object DateConverter {
    fun convertMillisToString(timeMillis: Long): String {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timeMillis
        val sdf = SimpleDateFormat(PATTERN_DATE, Locale.getDefault())
        return sdf.format(calendar.time)
    }
}