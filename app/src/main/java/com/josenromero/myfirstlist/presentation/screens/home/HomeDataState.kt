package com.josenromero.myfirstlist.presentation.screens.home

import com.josenromero.myfirstlist.domain.Task

data class HomeDataState(
    val date: String = "",
    val summary: String = "",
    val completedTask: List<Task> = emptyList(),
    val pendingTask: List<Task> = emptyList()
)
