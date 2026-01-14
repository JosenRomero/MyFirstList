package com.josenromero.myfirstlist.presentation.screens.detail

sealed interface TaskScreenEvent {
    data object TaskCreated: TaskScreenEvent
}