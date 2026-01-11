package com.josenromero.myfirstlist.data

import android.content.Context
import com.josenromero.myfirstlist.domain.TaskLocalDataSource
import kotlinx.coroutines.CoroutineDispatcher

object DataSourceFactory {

    fun createDataSource(
        context: Context,
        dispatcher: CoroutineDispatcher
    ): TaskLocalDataSource {

        val database = TodoDatabase.getDatabase(context)

        return RoomTaskLocalDataSource(database.taskDao(), dispatcher)

    }

}