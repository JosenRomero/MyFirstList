package com.josenromero.myfirstlist.presentation.detail

import com.josenromero.myfirstlist.domain.Category

data class TaskScreenState(
    val taskName: String = "",
    val taskDescription: String? = null,
    val category: Category? = null,
    val isTaskDone: Boolean = false
)
