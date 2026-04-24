package com.example.lifehacks

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {


    private val questions = listOf(
        Pair("Putting a wooden spoon over boiling water stops it overflowing.", true),
        Pair("Charging a phone in the microwave gives 100% battery.", false),
        Pair("Use a hair dryer to remove stickers easily.", true)
    )

    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find all Views
        val viewWelcome = findViewById<LinearLayout>(R.id.viewWelcome)
        val viewQuiz = findViewById<LinearLayout>(R.id.viewQuiz)
        val viewScore = findViewById<LinearLayout>(R.id.viewScore)

        val tvQuestion = findViewById<TextView>(R.id.tvQuestion)
        val tvFeedback = findViewById<TextView>(R.id.tvFeedback)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val tvReviewList = findViewById<TextView>(R.id.tvReviewList)


        findViewById<Button>(R.id.btnStart).setOnClickListener {
            viewWelcome.visibility = View.GONE
            viewQuiz.visibility = View.VISIBLE
            showQuestion(tvQuestion, tvFeedback, btnNext)
        }


        findViewById<Button>(R.id.btnLegit).setOnClickListener { checkAnswer(true, tvFeedback, btnNext) }


        findViewById<Button>(R.id.btnFake).setOnClickListener { checkAnswer(false, tvFeedback, btnNext) }


        btnNext.setOnClickListener {
            currentIndex++
            if (currentIndex < questions.size) {
                showQuestion(tvQuestion, tvFeedback, btnNext)
            } else {
                viewQuiz.visibility = View.GONE
                viewScore.visibility = View.VISIBLE
                showFinalResults()
            }
        }


        findViewById<Button>(R.id.btnReview).setOnClickListener {
            var review = ""
            questions.forEach { review += "${it.first} -> ${if(it.second) "Legit" else "Fake"}\n\n" }
            tvReviewList.text = review
            tvReviewList.visibility = View.VISIBLE
        }
    }

    private fun showQuestion(tvQ: TextView, tvF: TextView, btnN: Button) {
        tvQ.text = questions[currentIndex].first
        tvF.visibility = View.INVISIBLE
        btnN.visibility = View.INVISIBLE
    }

    private fun checkAnswer(userAnswer: Boolean, tvF: TextView, btnN: Button) {
        if (userAnswer == questions[currentIndex].second) {
            score++
            tvF.text = "Correct! This LifeHack works."
        } else {
            tvF.text = "Wrong! That's a LifeHack fail."
        }
        tvF.visibility = View.VISIBLE
        btnN.visibility = View.VISIBLE
    }

    private fun showFinalResults() {
        findViewById<TextView>(R.id.tvFinalScore).text = "Score: $score / ${questions.size}"
        findViewById<TextView>(R.id.tvPersonalFeedback).text = if (score == questions.size) "LifeHacks Master!" else "Keep learning!"
    }
}
