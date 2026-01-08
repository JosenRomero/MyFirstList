package com.josenromero.myfirstlist.presentation.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.josenromero.myfirstlist.data.FakeTaskLocalDataSource
import com.josenromero.myfirstlist.domain.Task
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.util.UUID

class TaskScreenViewModel: ViewModel() {

    private val fakeTaskLocalDataSource = FakeTaskLocalDataSource

    var state by mutableStateOf(TaskScreenState())
        private set

    private val eventChannel = Channel<TaskScreenEvent>()

    val event = eventChannel.receiveAsFlow()

    fun onAction(action: TaskScreenAction) {
        viewModelScope.launch {
            when (action) {
                // TaskScreenAction.Back -> TODO()
                is TaskScreenAction.ChangeTaskCategory -> {
                    state = state.copy(
                        category = action.category
                    )
                }

                is TaskScreenAction.ChangeTaskDone -> {
                    state = state.copy(
                        isTaskDone = action.isTaskDone
                    )
                }

                TaskScreenAction.SaveTask -> {

                    val task = Task(
                        id = UUID.randomUUID().toString(),
                        title = state.taskName.toString(),
                        description = state.taskDescription.toString(),
                        isCompleted = state.isTaskDone,
                        category = state.category
                    )

                    fakeTaskLocalDataSource.addTask(task)

                    eventChannel.send(TaskScreenEvent.TaskCreated)

                }

                else -> Unit
            }
        }
    }

}