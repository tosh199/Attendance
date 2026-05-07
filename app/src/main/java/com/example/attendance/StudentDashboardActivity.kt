package com.example.attendance

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.attendance.databinding.ActivityStudentDashboardBinding

class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityStudentDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnLogout.setOnClickListener {
            finish() // Go back to login
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
        }

        binding.cardPrimeOverview.setOnClickListener {
            val intent = android.content.Intent(this, PrimerAiActivity::class.java)
            startActivity(intent)
        }

        binding.btnViewDetails.setOnClickListener {
            val intent = android.content.Intent(this, PrimerAiActivity::class.java)
            startActivity(intent)
        }

        binding.cardAttendance.setOnClickListener {
            val intent = android.content.Intent(this, AttendanceHistoryActivity::class.java)
            startActivity(intent)
        }

        binding.cardCognitive.setOnClickListener {
            val intent = android.content.Intent(this, CognitiveActivity::class.java)
            startActivity(intent)
        }

        binding.cardMarkAttendance.setOnClickListener {
            val intent = android.content.Intent(this, SelfAttendanceActivity::class.java)
            startActivity(intent)
        }

        binding.viewRecentActivity.setOnClickListener {
            Toast.makeText(this, "Recent Activity Clicked", Toast.LENGTH_SHORT).show()
        }
    }
}