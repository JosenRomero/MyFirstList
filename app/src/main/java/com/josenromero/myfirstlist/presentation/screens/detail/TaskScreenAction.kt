package com.josenromero.myfirstlist.presentation.screens.detail

import com.josenromero.myfirstlist.domain.Category

sealed interface TaskScreenAction {
    data object SaveTask: TaskScreenAction
    data object Back: TaskScreenAction
    data class ChangeTaskCategory(val category: Category?): TaskScreenAction
    data class ChangeTaskDone(val isTaskDone: Boolean): TaskScreenAction
}