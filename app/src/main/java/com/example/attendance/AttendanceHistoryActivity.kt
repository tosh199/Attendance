package com.example.attendance

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.attendance.databinding.ActivityAttendanceHistoryBinding

class AttendanceHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAttendanceHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAttendanceHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnBack.setOnClickListener { finish() }
        
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val mockData = listOf(
            AttendanceRecord("May 15, 2024", "Present", "Mobile App Dev"),
            AttendanceRecord("May 14, 2024", "Present", "Cloud Computing"),
            AttendanceRecord("May 13, 2024", "Absent", "Software Engineering"),
            AttendanceRecord("May 12, 2024", "Present", "Mobile App Dev"),
            AttendanceRecord("May 11, 2024", "Present", "Cloud Computing"),
            AttendanceRecord("May 10, 2024", "Present", "Database Systems"),
            AttendanceRecord("May 09, 2024", "Absent", "Software Engineering")
        )

        binding.rvAttendance.layoutManager = LinearLayoutManager(this)
        binding.rvAttendance.adapter = AttendanceAdapter(mockData)
    }
}