package com.example.attendance

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.attendance.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var isTeacherRole = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRoleToggle()
        setupLoginButton()
    }

    private fun setupLoginButton() {
        binding.btnLogin.setOnClickListener {
            if (!isTeacherRole) {
                // Navigate to Student Dashboard
                val intent = android.content.Intent(this, StudentDashboardActivity::class.java)
                startActivity(intent)
            } else {
                // Navigate to Teacher Dashboard
                val intent = android.content.Intent(this, TeacherDashboardActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun setupRoleToggle() {
        binding.tvRoleTeacher.setOnClickListener {
            if (!isTeacherRole) {
                isTeacherRole = true
                updateUIForRole()
            }
        }

        binding.tvRoleStudent.setOnClickListener {
            if (isTeacherRole) {
                isTeacherRole = false
                updateUIForRole()
            }
        }
    }

    private fun updateUIForRole() {
        if (isTeacherRole) {
            binding.tvRoleTeacher.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.tvRoleStudent.setTextColor(ContextCompat.getColor(this, R.color.text_hint))
            binding.tvLoginTitle.text = getString(R.string.login_teacher)
            binding.tilId.hint = getString(R.string.id_teacher)
        } else {
            binding.tvRoleTeacher.setTextColor(ContextCompat.getColor(this, R.color.text_hint))
            binding.tvRoleStudent.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.tvLoginTitle.text = getString(R.string.login_student)
            binding.tilId.hint = getString(R.string.id_student)
        }
    }
}