package com.example.bocchi.ui.geoquiz

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import com.example.bocchi.R
import com.example.bocchi.databinding.ActivityGeoCheatBinding
import com.example.bocchi.ui.base.BaseActivity

private const val TAG = "GeoCheatActivity"

class GeoCheatActivity : BaseActivity() {
    private lateinit var binding: ActivityGeoCheatBinding
    private var answerIsTrue: Boolean = false
    private val cheatViewModel: GeoCheatViewModel by viewModels()

    companion object {
        private const val EXTRA_ANSWER_IS_TRUE =
            "com.example.android.geoquiz.answer_is_true"

        const val EXTRA_ANSWER_SHOWN =
            "com.example.android.geoquiz.answer_shown"

        fun newIntent(packageContext: Context, answerIsTrue: Boolean):
                Intent {
            return Intent(
                packageContext,
                GeoCheatActivity::class.java
            ).apply {
                putExtra(EXTRA_ANSWER_IS_TRUE, answerIsTrue)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGeoCheatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setCenterTitle(TAG)

        answerIsTrue = intent.getBooleanExtra(EXTRA_ANSWER_IS_TRUE, false)
        binding.btnShowAnswer.setOnClickListener {
            showAnswer()
            setAnswerShownResult(true)
        }

        binding.btnHideAnswer.setOnClickListener {
            setAnswerShownResult(false)
            finish()
        }
        if (cheatViewModel.isAnswerShown) {
            showAnswer()
            setAnswerShownResult(true)
        }
    }

    private fun showAnswer() {
        val answerText = if (answerIsTrue) {
            R.string.true_button
        } else {
            R.string.false_button
        }
        binding.tvAnswer.setText(answerText)
    }

    private fun setAnswerShownResult(isAnswerShown: Boolean) {
        cheatViewModel.isAnswerShown = isAnswerShown
        val data = Intent().apply {
            putExtra(EXTRA_ANSWER_SHOWN, isAnswerShown)
        }
        setResult(Activity.RESULT_OK, data)
        binding.btnHideAnswer.isEnabled = !isAnswerShown
    }
}