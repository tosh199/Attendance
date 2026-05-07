package com.example.attendance

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class QuestionAdapter(private val questions: List<Question>) :
    RecyclerView.Adapter<QuestionAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDifficulty: TextView = view.findViewById(R.id.tvDifficulty)
        val tvQuestion: TextView = view.findViewById(R.id.tvQuestionText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_question, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val question = questions[position]
        holder.tvQuestion.text = question.text
        holder.tvDifficulty.text = question.difficulty

        val context = holder.itemView.context
        when (question.difficulty.lowercase()) {
            "easy" -> {
                holder.tvDifficulty.setBackgroundResource(R.drawable.difficulty_bg_easy)
            }
            "medium" -> {
                holder.tvDifficulty.setBackgroundResource(R.drawable.difficulty_bg_medium)
            }
            "hard" -> {
                holder.tvDifficulty.setBackgroundResource(R.drawable.difficulty_bg_hard)
            }
        }
    }

    override fun getItemCount() = questions.size
}
