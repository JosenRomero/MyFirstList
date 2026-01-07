package com.josenromero.myfirstlist.presentation.detail

import androidx.compose.foundation.text.input.TextFieldState
import com.josenromero.myfirstlist.domain.Category

data class TaskScreenState(
    val taskName: TextFieldState = TextFieldState(),
    val taskDescription: TextFieldState = TextFieldState(),
    val category: Category? = null,
    val isTaskDone: Boolean = false
)
