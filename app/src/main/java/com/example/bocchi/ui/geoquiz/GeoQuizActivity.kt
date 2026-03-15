package com.example.bocchi.ui.geoquiz

import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import com.example.bocchi.R
import com.example.bocchi.databinding.ActivityGeoQuizBinding
import com.example.bocchi.ui.base.BaseActivity

private const val TAG = "GeoQuizActivity"

// 进程销毁时保存数据
private const val KEY_INDEX = "index"

class GeoQuizActivity : BaseActivity() {
    private lateinit var binding: ActivityGeoQuizBinding

    // 使用by lazy关键字，可以确保quizViewModel属性是val类型，而不是var类型
    // 且quizViewModel的计算和赋值只在首次获取quizViewModel时才会发生。
    private val quizViewModel: QuizViewModel by viewModels()

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            quizViewModel.isCheater =
                data?.getBooleanExtra(GeoCheatActivity.EXTRA_ANSWER_SHOWN, false) ?: false
            if (quizViewModel.isCheater) {
                quizViewModel.cheatNumber++
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGeoQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setCenterTitle(TAG)

        // 进程销毁时保存数据
        val currentIndex = savedInstanceState?.getInt(KEY_INDEX, 0) ?: 0
        quizViewModel.currentIndex = currentIndex

        binding.btnTrue.setOnClickListener {
            checkAnswer(true)
        }
        binding.btnFalse.setOnClickListener {
            checkAnswer(false)
        }

        binding.btnCheat.setOnClickListener {
            val answerIsTrue = quizViewModel.currentQuestionAnswer
            val intent = GeoCheatActivity.newIntent(
                this@GeoQuizActivity,
                answerIsTrue
            )
            launcher.launch(intent)
        }

        binding.btnNext.setOnClickListener {
            quizViewModel.moveToNext()
            updateQuestion()
        }
        binding.btnPrev.setOnClickListener {
            quizViewModel.moveToPrev()
            updateQuestion()
        }
        binding.tvQuestion.setOnClickListener {
            quizViewModel.moveToNext()
            updateQuestion()
        }
        updateQuestion()
    }

    // 进程销毁时保存数据
    // 通过覆盖 Activity.onSaveInstanceState(Bundle)的方式，把数据添加到保留实例状态里。
    override fun onSaveInstanceState(savedInstanceState: Bundle) {
        super.onSaveInstanceState(savedInstanceState)
        savedInstanceState.putInt(KEY_INDEX, quizViewModel.currentIndex)
    }

    private fun updateQuestion() {
        val questionTextResId = quizViewModel.currentQuestionText
        binding.tvQuestion.setText(questionTextResId)
        quizViewModel.isCheater = false
        updateButtonStateByTextView()
    }

    private fun checkAnswer(userAnswer: Boolean) {
        quizViewModel.setCurrentQuestionIsAnswered()
        val correctAnswer = quizViewModel.currentQuestionAnswer
        val messageResId = when {
            quizViewModel.isCheater -> R.string.judgment_toast
            userAnswer == correctAnswer -> R.string.correct_toast
            else -> R.string.incorrect_toast
        }
        Toast.makeText(this, messageResId, Toast.LENGTH_SHORT).show()
        updateButtonStateByTextView()
    }

    private fun updateButtonStateByTextView() {
        val isAnswered = quizViewModel.currentQuestionIsAnswered
        binding.btnTrue.isEnabled = !isAnswered
        binding.btnFalse.isEnabled = !isAnswered
        if (quizViewModel.cheatNumber >= 3) {
            binding.btnCheat.isEnabled = false
        }
    }
}
