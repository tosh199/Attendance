package com.example.attendance

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.attendance.databinding.ActivityTeacherDashboardBinding

class TeacherDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTeacherDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTeacherDashboardBinding.inflate(layoutInflater)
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
            finish()
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
        }

        binding.cardTakeAttendance.setOnClickListener {
            val intent = Intent(this, TakeAttendanceActivity::class.java)
            startActivity(intent)
        }

        binding.cardViewReports.setOnClickListener {
            Toast.makeText(this, "View Reports Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.cardPrimerAi.setOnClickListener {
            val intent = Intent(this, PrimerAiActivity::class.java)
            startActivity(intent)
        }
    }
}
