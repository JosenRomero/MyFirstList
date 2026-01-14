package com.josenromero.myfirstlist.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.josenromero.myfirstlist.presentation.screens.detail.TaskScreenRoot
import com.josenromero.myfirstlist.presentation.screens.detail.TaskScreenViewModel
import com.josenromero.myfirstlist.presentation.screens.home.HomeScreenRoot
import com.josenromero.myfirstlist.presentation.screens.home.HomeScreenViewModel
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

                val viewModel: HomeScreenViewModel = hiltViewModel()

                HomeScreenRoot(
                    navigateToTaskScreen = { taskId ->
                        navController.navigate(TaskScreenDestination(taskId))
                    },
                    viewModel = viewModel
                )
            }
            composable<TaskScreenDestination> {

                val viewModel: TaskScreenViewModel = hiltViewModel()

                TaskScreenRoot(
                    navigateToBack = {
                        navController.navigateUp()
                    },
                    viewModel = viewModel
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