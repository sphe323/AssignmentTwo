package com.example.lifehackquiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class ReviewAdapter(private val reviewItems: List<ScoreActivity.ReviewItem>) :
    RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val item = reviewItems[position]
        holder.bind(item)
    }

    override fun getItemCount() = reviewItems.size

    class ReviewViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cardView: CardView = itemView.findViewById(R.id.reviewCard)
        private val questionNumber: TextView = itemView.findViewById(R.id.questionNumber)
        private val statementText: TextView = itemView.findViewById(R.id.statementText)
        private val answerText: TextView = itemView.findViewById(R.id.answerText)
        private val explanationText: TextView = itemView.findViewById(R.id.explanationText)
        private val statusText: TextView = itemView.findViewById(R.id.statusText)

        fun bind(item: ScoreActivity.ReviewItem) {
            questionNumber.text = "Question ${item.questionNumber}"
            statementText.text = item.statement
            val answer = if (item.isHack) "Answer: Hack (True)" else "Answer: Myth (False)"
            answerText.text = answer
            explanationText.text = "Explanation: ${item.explanation}"

            if (item.userCorrect) {
                statusText.text = "Status: Correct"
                statusText.setTextColor(itemView.context.getColor(android.R.color.holo_green_dark))
                cardView.setCardBackgroundColor(itemView.context.getColor(android.R.color.white))
            } else {
                statusText.text = "Status: Incorrect"
                statusText.setTextColor(itemView.context.getColor(android.R.color.holo_red_dark))
                cardView.setCardBackgroundColor(itemView.context.getColor(android.R.color.white))
            }
        }
    }
}