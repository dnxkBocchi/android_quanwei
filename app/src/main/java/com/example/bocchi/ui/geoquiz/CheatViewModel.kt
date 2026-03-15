package com.example.bocchi.ui.geoquiz

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

private const val KEY_ANSWER_SHOWN = "answer_shown"

class GeoCheatViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    var isAnswerShown: Boolean
        get() = savedStateHandle[KEY_ANSWER_SHOWN] ?: false
        set(value) {
            savedStateHandle[KEY_ANSWER_SHOWN] = value
        }
}