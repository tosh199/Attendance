package com.example.attendance

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.attendance.databinding.ActivityTakeAttendanceBinding

class TakeAttendanceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTakeAttendanceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTakeAttendanceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnBack.setOnClickListener { finish() }
        
        setupRecyclerView()
        
        binding.btnSubmit.setOnClickListener {
            Toast.makeText(this, "Attendance Submitted Successfully", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun setupRecyclerView() {
        val mockStudents = listOf(
            Student("101", "John Doe", "john@example.com"),
            Student("102", "Jane Smith", "jane@example.com"),
            Student("103", "Alice Johnson", "alice@example.com"),
            Student("104", "Bob Brown", "bob@example.com"),
            Student("105", "Charlie Wilson", "charlie@example.com"),
            Student("106", "David Miller", "david@example.com"),
            Student("107", "Eva Davis", "eva@example.com")
        )

        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = StudentAdapter(mockStudents)
    }
}
