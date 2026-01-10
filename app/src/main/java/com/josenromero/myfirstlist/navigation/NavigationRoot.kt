package com.josenromero.myfirstlist.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.josenromero.myfirstlist.presentation.detail.TaskScreenRoot
import com.josenromero.myfirstlist.presentation.home.HomeScreenRoot
import kotlinx.serialization.Serializable

@Composable
fun NavigationRoot() {

    val navController = rememberNavController()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        NavHost(
            navController = navController,
            startDestination = HomeScreenDestination
        ) {
            composable<HomeScreenDestination> {
                HomeScreenRoot(
                    navigateToTaskScreen = { taskId ->
                        navController.navigate(TaskScreenDestination(taskId))
                    }
                )
            }
            composable<TaskScreenDestination> {
                TaskScreenRoot(
                    navigateToBack = {
                        navController.navigateUp()
                    }
                )
            }
        }
    }

}

@Serializable
object HomeScreenDestination

@Serializable
data class TaskScreenDestination (
    val taskId: String? = null
)