package com.josenromero.myfirstlist.data

import com.josenromero.myfirstlist.domain.Task
import com.josenromero.myfirstlist.domain.TaskLocalDataSource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RoomTaskLocalDataSource @Inject constructor(
    private val taskDao: TaskDao,
    private val dispatcherI0: CoroutineDispatcher = Dispatchers.IO
): TaskLocalDataSource {

    override val taskFlow: Flow<List<Task>>
        get() =
            taskDao.getAllTasks().map { tasks ->
                tasks.map { taskEntity ->
                    taskEntity.toTask()
                }
            }.flowOn(dispatcherI0)


    override suspend fun addTask(task: Task) {
        withContext(dispatcherI0) {
            val taskEntity = TaskEntity.fromTask(task)
            taskDao.upsertTask(taskEntity)
        }
    }

    override suspend fun updateTask(task: Task) {
        withContext(dispatcherI0) {
            val taskEntity = TaskEntity.fromTask(task)
            taskDao.upsertTask(taskEntity)
        }
    }

    override suspend fun removeTask(task: Task) {
        withContext(dispatcherI0) {
            taskDao.deleteTaskById(task.id)
        }
    }

    override suspend fun deleteAllTasks() {
        withContext(dispatcherI0) {
            taskDao.deleteAllTasks()
        }
    }

    override suspend fun getTaskById(id: String): Task? {
        return withContext(dispatcherI0) {
            taskDao.getTaskById(id)?.toTask()
        }
    }

}