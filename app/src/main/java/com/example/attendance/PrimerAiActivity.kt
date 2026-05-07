package com.example.attendance

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.attendance.databinding.ActivityPrimerAiBinding
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch

class PrimerAiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPrimerAiBinding
    
    // TODO: Replace with your actual Gemini API Key from Google AI Studio
    private val GEMINI_API_KEY = "AIzaSyDQAxFqFRPY0pkMplFwIi3u2xasGePwCSg"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPrimerAiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupTopicDropdown()
        setupListeners()
    }

    private fun setupTopicDropdown() {
        val defaultTopics = listOf(
            "Android Architecture",
            "Kotlin Coroutines",
            "Jetpack Compose",
            "Data Binding",
            "Navigation Component",
            "Room Database",
            "Retrofit Library"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, defaultTopics)
        binding.autoCompleteTopic.setAdapter(adapter)
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { finish() }

        binding.btnGenerate.setOnClickListener {
            val selectedTopic = binding.autoCompleteTopic.text.toString()
            if (selectedTopic.isNotEmpty()) {
                generateOverviewWithAI(selectedTopic)
            } else {
                Toast.makeText(this, "Please select or type a topic", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generateOverviewWithAI(topic: String) {
        // Validation check (Corrected: removed the blocking "BxZTuv" check)
        if (GEMINI_API_KEY == "YOUR_API_KEY_HERE" || GEMINI_API_KEY.isEmpty()) {
            Toast.makeText(this, "Please add your Gemini API Key in PrimerAiActivity", Toast.LENGTH_LONG).show()
            return
        }

        val generativeModel = GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = GEMINI_API_KEY
        )

        binding.progressBar.visibility = View.VISIBLE
        binding.cardResult.visibility = View.GONE
        binding.btnGenerate.isEnabled = false

        val prompt = "Give a concise and easy to understand overview of the topic: $topic. " +
                     "Use bullet points for key concepts. Keep it under 150 words. " +
                     "Focus on helping a student understand this concept before a teacher explains it in class."

        lifecycleScope.launch {
            try {
                val response = generativeModel.generateContent(prompt)
                val responseText = response.text ?: "AI returned an empty response."
                
                binding.progressBar.visibility = View.GONE
                binding.cardResult.visibility = View.VISIBLE
                
                animateTextTyping(responseText)
                
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                // This will now show the REAL error from Google (e.g., "API Key not found" or "User location not supported")
                val errorMsg = e.localizedMessage ?: e.message ?: "Unknown error"
                Toast.makeText(this@PrimerAiActivity, "AI Error: $errorMsg", Toast.LENGTH_LONG).show()
                android.util.Log.e("GeminiAI", "Error: $errorMsg", e)
            } finally {
                binding.btnGenerate.isEnabled = true
            }
        }
    }

    private fun animateTextTyping(text: String) {
        binding.tvResultContent.text = ""
        lifecycleScope.launch {
            text.split(" ").forEach { word ->
                binding.tvResultContent.append("$word ")
                kotlinx.coroutines.delay(50) // Adjust speed here
            }
        }
    }
}