package com.example.bocchi.ui.geoquiz

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bocchi.R
import com.example.bocchi.data.geoquiz.Question
import com.example.bocchi.databinding.ActivityGeoQuizBinding

class GeoQuizActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGeoQuizBinding

    private val questionBank =
        listOf(
            Question(R.string.question_australia, true),
            Question(R.string.question_oceans, true),
            Question(R.string.question_mideast, false),
            Question(R.string.question_africa, false),
            Question(R.string.question_americas, true),
            Question(R.string.question_asia, true),
        )

    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGeoQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnTrue.setOnClickListener {
            checkAnswer(true)
        }

        binding.btnFalse.setOnClickListener {
            checkAnswer(false)
        }

        binding.btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % questionBank.size
            updateQuestion()
        }
        binding.btnPrev.setOnClickListener {
            currentIndex =
                if (currentIndex - 1 < 0) {
                    questionBank.size - 1
                } else {
                    currentIndex - 1
                }
            updateQuestion()
        }
        binding.tvQuestion.setOnClickListener {
            currentIndex = (currentIndex + 1) % questionBank.size
            updateQuestion()
        }
        updateQuestion()
    }

    private fun updateQuestion() {
        val questionTextResId = questionBank[currentIndex].textResId
        binding.tvQuestion.setText(questionTextResId)
        updateButtonStateByTextView()
    }

    private fun checkAnswer(userAnswer: Boolean) {
        questionBank[currentIndex].isAnswered = true
        val correctAnswer = questionBank[currentIndex].answer
        val messageResId =
            if (userAnswer == correctAnswer) {
                R.string.correct_toast
            } else {
                R.string.incorrect_toast
            }
        Toast.makeText(this, messageResId, Toast.LENGTH_SHORT).show()
        updateButtonStateByTextView()
    }

    private fun updateButtonStateByTextView() {
        val isAnswered = questionBank[currentIndex].isAnswered
        binding.btnTrue.isEnabled = !isAnswered
        binding.btnFalse.isEnabled = !isAnswered
    }
}
