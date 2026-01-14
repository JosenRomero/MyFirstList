package com.josenromero.myfirstlist.presentation.screens.home.providers

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.josenromero.myfirstlist.domain.Category
import com.josenromero.myfirstlist.domain.Task
import com.josenromero.myfirstlist.presentation.screens.home.HomeDataState

class HomeScreenPreviewProvider: PreviewParameterProvider<HomeDataState> {
    override val values: Sequence<HomeDataState>
        get() = sequenceOf(
            HomeDataState(
                date = "January 1, 2026",
                summary = "5 incomplete, 5 completed",
                completedTask = completedTask,
                pendingTask = pendingTask
            )
        )
}

val completedTask = mutableListOf<Task>()
    .apply {
        repeat(5) {
            add(
                Task(
                    id = it.toString(),
                    title = "Task $it",
                    description = "Description $it",
                    category = Category.WORK
                )
            )
        }
    }

val pendingTask = mutableListOf<Task>()
    .apply {
        repeat(5) {
            add(
                Task(
                    id = (it+10).toString(),
                    title = "Task $it",
                    description = "Description $it",
                    category = Category.OTHER,
                    isCompleted = true
                )
            )
        }

    }