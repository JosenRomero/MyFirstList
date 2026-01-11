package com.josenromero.myfirstlist.presentation.detail

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.toRoute
import com.josenromero.myfirstlist.TodoApplication
import com.josenromero.myfirstlist.domain.Task
import com.josenromero.myfirstlist.domain.TaskLocalDataSource
import com.josenromero.myfirstlist.navigation.TaskScreenDestination
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.util.UUID

class TaskScreenViewModel(
    savedStateHandle: SavedStateHandle,
    private val taskLocalDataSource: TaskLocalDataSource
): ViewModel() {

    var state by mutableStateOf(TaskScreenState())
        private set

    private val eventChannel = Channel<TaskScreenEvent>()

    val event = eventChannel.receiveAsFlow()

    val taskData = savedStateHandle.toRoute<TaskScreenDestination>()

    private var editedTask: Task? = null

    init {

        taskData.taskId?.let {
            viewModelScope.launch {

                taskLocalDataSource.getTaskById(taskData.taskId)?.let { task ->

                    editedTask = task

                    state = state.copy(
                        taskName = TextFieldState(task.title),
                        taskDescription = TextFieldState(task.description ?: ""),
                        isTaskDone = task.isCompleted,
                        category = task.category
                    )

                }

            }
        }
    }

    fun onAction(action: TaskScreenAction) {
        viewModelScope.launch {
            when (action) {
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

                    editedTask?.let {

                        // update task
                        taskLocalDataSource.updateTask(
                            task = it.copy(
                                id = it.id,
                                title = state.taskName.text.toString(),
                                description = state.taskDescription.text.toString(),
                                isCompleted = state.isTaskDone,
                                category = state.category
                            )
                        )

                    } ?: run {

                        // create task
                        val task = Task(
                            id = UUID.randomUUID().toString(),
                            title = state.taskName.text.toString(),
                            description = state.taskDescription.text.toString(),
                            isCompleted = state.isTaskDone,
                            category = state.category
                        )

                        taskLocalDataSource.addTask(task)

                    }

                    eventChannel.send(TaskScreenEvent.TaskCreated)

                }

                else -> Unit
            }
        }
    }

    companion object {

        val Factory: ViewModelProvider.Factory = viewModelFactory {

            initializer {
                val savedStateHandle = createSavedStateHandle()
                val dataSource = (this[APPLICATION_KEY] as TodoApplication).dataSource

                TaskScreenViewModel(
                    savedStateHandle = savedStateHandle,
                    taskLocalDataSource = dataSource
                )
            }
        }

    }

}