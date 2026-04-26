package com.example.lifehackquiz

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ScoreActivity : AppCompatActivity() {

    private lateinit var scoreDisplay: TextView
    private lateinit var feedbackMessage: TextView
    private lateinit var reviewButton: Button
    private lateinit var recyclerView: RecyclerView

    private var score = 0
    private var totalQuestions = 0
    private lateinit var questions: Array<Question>
    private lateinit var userAnswers: BooleanArray

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        score = intent.getIntExtra("TOTAL_SCORE", 0)
        totalQuestions = intent.getIntExtra("TOTAL_QUESTIONS", 0)
        questions = intent.getSerializableExtra("QUESTIONS_ARRAY") as Array<Question>
        userAnswers = intent.getBooleanArrayExtra("USER_ANSWERS_ARRAY") ?: BooleanArray(0)

        initializeViews()
        displayScore()

        reviewButton.setOnClickListener {
            toggleReview()
        }
    }

    private fun initializeViews() {
        scoreDisplay = findViewById(R.id.scoreDisplay)
        feedbackMessage = findViewById(R.id.feedbackMessage)
        reviewButton = findViewById(R.id.reviewButton)
        recyclerView = findViewById(R.id.reviewRecyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.visibility = android.view.View.GONE
    }

    private fun displayScore() {
        val percentage = (score.toDouble() / totalQuestions) * 100
        scoreDisplay.text = "Your Score: $score / $totalQuestions (" + String.format("%.1f", percentage) + "%)"

        val feedback = when {
            percentage >= 80 -> "Master Hacker!\nYou really know your life hacks!"
            percentage >= 60 -> "Getting There!\nGood job, but keep learning!"
            percentage >= 40 -> "Keep Practicing!\nYou will get better at spotting myths!"
            else -> "Stay Safe Online!\nDon't believe everything you read!"
        }

        feedbackMessage.text = feedback
    }

    private fun toggleReview() {
        if (recyclerView.visibility == android.view.View.GONE) {
            recyclerView.visibility = android.view.View.VISIBLE
            reviewButton.text = "Hide Review"

            val reviewItems = questions.mapIndexed { index, question ->
                ReviewItem(
                    questionNumber = index + 1,
                    statement = question.statement,
                    isHack = question.isHack,
                    explanation = question.explanation,
                    userCorrect = if (index < userAnswers.size) userAnswers[index] else false
                )
            }

            val adapter = ReviewAdapter(reviewItems)
            recyclerView.adapter = adapter
        } else {
            recyclerView.visibility = android.view.View.GONE
            reviewButton.text = "Review Answers"
        }
    }

    data class ReviewItem(
        val questionNumber: Int,
        val statement: String,
        val isHack: Boolean,
        val explanation: String,
        val userCorrect: Boolean
    )
}