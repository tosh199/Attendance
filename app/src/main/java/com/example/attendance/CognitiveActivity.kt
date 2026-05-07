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
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.attendance.databinding.ActivityCognitiveBinding
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch

class CognitiveActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCognitiveBinding
    private val GEMINI_API_KEY = "AIzaSyBxZTuv_rCGc9zEDyMEaWWQSJruCpG9jmg"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCognitiveBinding.inflate(layoutInflater)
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
        val topics = listOf(
            "Android Basics",
            "Kotlin Programming",
            "UI Design with XML",
            "Jetpack Compose",
            "Data Persistence",
            "Networking with Retrofit",
            "Multithreading"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, topics)
        binding.autoCompleteTopic.setAdapter(adapter)
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { finish() }

        binding.btnGenerate.setOnClickListener {
            val selectedTopic = binding.autoCompleteTopic.text.toString()
            if (selectedTopic.isNotEmpty()) {
                generateQuestions(selectedTopic)
            } else {
                Toast.makeText(this, "Please select a topic", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generateQuestions(topic: String) {
        val generativeModel = GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = GEMINI_API_KEY
        )

        binding.progressBar.visibility = View.VISIBLE
        binding.rvQuestions.visibility = View.GONE
        binding.btnGenerate.isEnabled = false

        val prompt = "Generate 6 practice questions about '$topic'. " +
                     "2 Easy, 2 Medium, and 2 Hard. " +
                     "Format each question exactly like this: " +
                     "DIFFICULTY: [Easy/Medium/Hard] | QUESTION: [Question text] " +
                     "Do not include any other text."

        lifecycleScope.launch {
            try {
                val response = generativeModel.generateContent(prompt)
                val responseText = response.text ?: ""
                val questions = parseQuestions(responseText)
                
                if (questions.isNotEmpty()) {
                    displayQuestions(questions)
                } else {
                    Toast.makeText(this@CognitiveActivity, "Could not generate questions. Try again.", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                val errorMsg = e.localizedMessage ?: "AI Error occurred"
                Toast.makeText(this@CognitiveActivity, "Error: $errorMsg", Toast.LENGTH_LONG).show()
            } finally {
                binding.progressBar.visibility = View.GONE
                binding.btnGenerate.isEnabled = true
            }
        }
    }

    private fun parseQuestions(text: String): List<Question> {
        val questionList = mutableListOf<Question>()
        val lines = text.split("\n")
        
        for (line in lines) {
            if (line.contains("DIFFICULTY:") && line.contains("| QUESTION:")) {
                try {
                    val difficulty = line.substringAfter("DIFFICULTY:").substringBefore("|").trim()
                    val questionText = line.substringAfter("QUESTION:").trim()
                    questionList.add(Question(questionText, difficulty))
                } catch (e: Exception) {
                    // Skip malformed lines
                }
            }
        }
        
        // Sort: Easy -> Medium -> Hard
        val difficultyOrder = listOf("Easy", "Medium", "Hard")
        return questionList.sortedBy { difficultyOrder.indexOf(it.difficulty) }
    }

    private fun displayQuestions(questions: List<Question>) {
        binding.rvQuestions.visibility = View.VISIBLE
        binding.rvQuestions.layoutManager = LinearLayoutManager(this)
        binding.rvQuestions.adapter = QuestionAdapter(questions)
    }
}
