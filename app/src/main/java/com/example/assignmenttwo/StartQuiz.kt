package com.example.lifehackquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class QuizActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var hackButton: Button
    private lateinit var mythButton: Button
    private lateinit var nextButton: Button
    private lateinit var feedbackCard: CardView
    private lateinit var feedbackText: TextView
    private lateinit var scoreText: TextView
    private lateinit var questionCounterText: TextView

    private val questions = QuestionDataSource.questions.shuffled()
    private var currentQuestionIndex = 0
    private var score = 0
    private var hasAnswered = false
    private var userAnswers = mutableListOf<Boolean>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        initializeViews()
        displayCurrentQuestion()

        hackButton.setOnClickListener { checkAnswer(true) }
        mythButton.setOnClickListener { checkAnswer(false) }
        nextButton.setOnClickListener { loadNextQuestion() }
    }

    private fun initializeViews() {
        questionText = findViewById(R.id.questionText)
        hackButton = findViewById(R.id.hackButton)
        mythButton = findViewById(R.id.mythButton)
        nextButton = findViewById(R.id.nextButton)
        feedbackCard = findViewById(R.id.feedbackCard)
        feedbackText = findViewById(R.id.feedbackText)
        scoreText = findViewById(R.id.scoreText)
        questionCounterText = findViewById(R.id.questionCounterText)

        nextButton.isEnabled = false
        feedbackCard.visibility = android.view.View.GONE
    }

    private fun displayCurrentQuestion() {
        hasAnswered = false
        nextButton.isEnabled = false
        feedbackCard.visibility = android.view.View.GONE

        val currentQuestion = questions[currentQuestionIndex]
        questionText.text = currentQuestion.statement
        questionCounterText.text = "Question ${currentQuestionIndex + 1} of ${questions.size}"
        scoreText.text = "Score: $score/${questions.size}"

        hackButton.setBackgroundColor(getColor(android.R.color.darker_gray))
        mythButton.setBackgroundColor(getColor(android.R.color.darker_gray))
    }

    private fun checkAnswer(selectedIsHack: Boolean) {
        if (hasAnswered) return

        hasAnswered = true
        val currentQuestion = questions[currentQuestionIndex]
        val isCorrect = (selectedIsHack == currentQuestion.isHack)

        if (isCorrect) {
            score++
            showFeedback(
                isCorrect = true,
                message = "Correct! " + currentQuestion.explanation
            )
        } else {
            val correctAnswer = if (currentQuestion.isHack) "Hack (True)" else "Myth (False)"
            showFeedback(
                isCorrect = false,
                message = "Wrong! That's a " + if(currentQuestion.isHack) "real hack" else "myth" + ".\nCorrect answer: $correctAnswer\n" + currentQuestion.explanation
            )
        }

        userAnswers.add(isCorrect)
        scoreText.text = "Score: $score/${questions.size}"
        nextButton.isEnabled = true

        if (selectedIsHack) {
            hackButton.setBackgroundColor(getColor(if(isCorrect) android.R.color.holo_green_dark else android.R.color.holo_red_dark))
            mythButton.setBackgroundColor(getColor(android.R.color.darker_gray))
        } else {
            mythButton.setBackgroundColor(getColor(if(isCorrect) android.R.color.holo_green_dark else android.R.color.holo_red_dark))
            hackButton.setBackgroundColor(getColor(android.R.color.darker_gray))
        }
    }

    private fun showFeedback(isCorrect: Boolean, message: String) {
        feedbackCard.visibility = android.view.View.VISIBLE
        feedbackText.text = message

        if (isCorrect) {
            feedbackCard.setCardBackgroundColor(getColor(android.R.color.holo_green_light))
        } else {
            feedbackCard.setCardBackgroundColor(getColor(android.R.color.holo_red_light))
        }
    }

    private fun loadNextQuestion() {
        if (currentQuestionIndex + 1 < questions.size) {
            currentQuestionIndex++
            displayCurrentQuestion()
        } else {
            val intent = Intent(this, ScoreActivity::class.java).apply {
                putExtra("TOTAL_SCORE", score)
                putExtra("TOTAL_QUESTIONS", questions.size)
                putExtra("QUESTIONS_ARRAY", questions.toTypedArray())
                putExtra("USER_ANSWERS_ARRAY", userAnswers.toBooleanArray())
            }
            startActivity(intent)
            finish()
        }
    }
}