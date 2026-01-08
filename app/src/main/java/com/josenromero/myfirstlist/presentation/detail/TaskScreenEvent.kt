package com.josenromero.myfirstlist.presentation.detail

sealed interface TaskScreenEvent {
    data object TaskCreated: TaskScreenEvent
}