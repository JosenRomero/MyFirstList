package com.josenromero.myfirstlist.presentation.screens.home

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.josenromero.myfirstlist.R
import com.josenromero.myfirstlist.presentation.screens.home.components.SectionTitle
import com.josenromero.myfirstlist.presentation.screens.home.components.SummaryInfo
import com.josenromero.myfirstlist.presentation.screens.home.components.TaskItem
import com.josenromero.myfirstlist.presentation.screens.home.providers.HomeScreenPreviewProvider
import com.josenromero.myfirstlist.ui.theme.MyFirstListTheme

@Composable
fun HomeScreenRoot(
    navigateToTaskScreen: (taskId: String?) -> Unit, // create task if taskId is null;  update task if taskId is not null
    viewModel: HomeScreenViewModel
) {

    val state = viewModel.state
    val event = viewModel.event

    val context= LocalContext.current

    LaunchedEffect(true) {

        event.collect { event ->

            when (event) {
                HomeScreenEvent.DeletedAllTasks -> {

                    Toast.makeText(
                        context,
                        context.getString(R.string.all_tasks_deleted),
                        Toast.LENGTH_SHORT
                    )

                }
                HomeScreenEvent.DeletedTask -> {

                    Toast.makeText(
                        context,
                        context.getString(R.string.task_deleted),
                        Toast.LENGTH_SHORT
                    )

                }
                HomeScreenEvent.UpdatedTasks -> {

                    Toast.makeText(
                        context,
                        context.getString(R.string.tasks_updated),
                        Toast.LENGTH_SHORT
                    )

                }
            }

        }

    }

    HomeScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is HomeScreenAction.OnClickTask -> {
                    navigateToTaskScreen(action.taskId)
                }
                HomeScreenAction.OnAddTask -> {
                    navigateToTaskScreen(null)
                }
                else -> viewModel.onAction(action)
            }
        }
    )

}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeDataState,
    onAction: (action: HomeScreenAction) -> Unit
) {

    var isMenuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.app_name),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                isMenuExpanded = true
                            }
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Add Task icon",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                        DropdownMenu(
                            expanded = isMenuExpanded,
                            onDismissRequest = { isMenuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                onClick = {
                                    onAction(HomeScreenAction.OnDeleteAllTasks)
                                    isMenuExpanded = false
                                },
                                text = {
                                    Text(
                                        text = stringResource(id = R.string.delete_all),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            )
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onAction(HomeScreenAction.OnAddTask)
                },
                content = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Task icon"
                    )
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            SummaryInfo(
                date = state.date,
                taskSummary = stringResource(
                    R.string.summary_info,
                    state.pendingTask.size
                ), // You have %s pending tasks
                completedTask = state.completedTask.size,
                totalTask = state.completedTask.size + state.pendingTask.size
            )

            if (state.completedTask.isEmpty() && state.pendingTask.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.no_tasks),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    stickyHeader {
                        SectionTitle(
                            modifier = Modifier
                                .fillParentMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.surface
                                ),
                            title = stringResource(R.string.completed_tasks)
                        )
                    }

                    items(
                        items = state.completedTask,
                        key = { task -> task.id }
                    ) { task ->
                        TaskItem(
                            modifier = Modifier
                                .clip(
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            onClickItem = {
                                onAction(HomeScreenAction.OnClickTask(task.id))
                            },
                            onDeleteItem = {
                                onAction(HomeScreenAction.OnDeleteTask(task))
                            },
                            onToggleCompletion = {
                                onAction(HomeScreenAction.OnToggleTask(task))
                            },
                            task = task,
                        )
                    }

                    stickyHeader {
                        SectionTitle(
                            modifier = Modifier
                                .fillParentMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.surface
                                ),
                            title = stringResource(R.string.pending_tasks)
                        )
                    }

                    items(
                        items = state.pendingTask,
                        key = { task -> task.id }
                    ) { task ->
                        TaskItem(
                            modifier = Modifier
                                .clip(
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            onClickItem = {
                                onAction(HomeScreenAction.OnClickTask(task.id))
                            },
                            onDeleteItem = {
                                onAction(HomeScreenAction.OnDeleteTask(task))
                            },
                            onToggleCompletion = {
                                onAction(HomeScreenAction.OnToggleTask(task))
                            },
                            task = task,
                        )
                    }

                }
            }
        }

    }
}

@Preview
@Composable
fun HomeScreenPreviewLight(
    @PreviewParameter(provider = HomeScreenPreviewProvider::class) state: HomeDataState
) {
    MyFirstListTheme {
        HomeScreen(
            state = HomeDataState(
                date = state.date,
                summary = state.summary,
                completedTask = state.completedTask,
                pendingTask = state.pendingTask
            ),
            onAction = {}
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun HomeScreenPreviewDark(
    @PreviewParameter(provider = HomeScreenPreviewProvider::class) state: HomeDataState
) {
    MyFirstListTheme {
        HomeScreen(
            state = state,
            onAction = {}
        )
    }
}