package com.example.attendance

data class AttendanceRecord(
    val date: String,
    val status: String, // "Present" or "Absent"
    val subject: String
)

data class Student(
    val id: String,
    val name: String,
    val email: String
)

data class Question(
    val text: String,
    val difficulty: String // "Easy", "Medium", "Hard"
)
