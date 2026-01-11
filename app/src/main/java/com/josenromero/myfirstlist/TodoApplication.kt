package com.josenromero.myfirstlist

import android.app.Application
import com.josenromero.myfirstlist.data.DataSourceFactory
import com.josenromero.myfirstlist.domain.TaskLocalDataSource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

class TodoApplication: Application() {

    val dispatcherI0: CoroutineDispatcher
        get() = Dispatchers.IO

    val dataSource: TaskLocalDataSource
        get() = DataSourceFactory.createDataSource(this, dispatcherI0)

}