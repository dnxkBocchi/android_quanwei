package com.example.bocchi.database.geoquiz

import androidx.annotation.StringRes

data class Question(
    // 在编译时就知道构造函数会提供有效的资源ID
    @StringRes val textResId: Int,
    val answer: Boolean,
    var isAnswered: Boolean = false,
)
