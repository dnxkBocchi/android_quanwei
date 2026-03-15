package com.example.bocchi.ui.geoquiz

import androidx.lifecycle.ViewModel
import com.example.bocchi.R
import com.example.bocchi.database.geoquiz.Question

private const val TAG = "QuizViewModel"

class QuizViewModel : ViewModel() {
    var currentIndex = 0
    var isCheater = false
    var cheatNumber = 0

    private val questionBank =
        listOf(
            Question(R.string.question_australia, true),
            Question(R.string.question_oceans, true),
            Question(R.string.question_mideast, false),
            Question(R.string.question_africa, false),
            Question(R.string.question_americas, true),
            Question(R.string.question_asia, true),
        )

    // 自定义 Getter：定义了一个只读属性
    // 每次访问，都会实时执行 get() 后面的代码，而不是存储一个静态的值。
    // get() = ...: 告诉编译器：“不要在内存里给这个变量开辟空间存值，每次调用再执行右边的逻辑。”
    val currentQuestionAnswer: Boolean
        get() = questionBank[currentIndex].answer

    val currentQuestionIsAnswered: Boolean
        get() = questionBank[currentIndex].isAnswered

    val currentQuestionText: Int
        get() = questionBank[currentIndex].textResId

    fun moveToNext() {
        currentIndex = (currentIndex + 1) % questionBank.size
    }

    fun moveToPrev() {
        currentIndex = (currentIndex - 1 + questionBank.size) % questionBank.size
    }

    fun setCurrentQuestionIsAnswered() {
        questionBank[currentIndex].isAnswered = true
    }
}