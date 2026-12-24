
package com.example.techfix.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Place

import com.example.techfix.data.local.TaskEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TechFixHomeScreen(
    tasks: List<TaskEntity>,
    onTaskComplete: (Int) -> Unit,
    onAddTask: (
        String,
        String,
        String,
        Double,
        Double
    ) -> Unit
) {
    // 0 = Tasks, 1 = Map, 2 = Add Task
    var selectedTab by rememberSaveable {
        mutableIntStateOf(0)
    }

    // ID of the task selected for viewing on Google Maps
    var selectedTaskId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (selectedTab) {
                            0 -> "TechFix - Daily Tasks"
                            1 -> "TechFix - Client Map"
                            2 -> "TechFix - Add Task"
                            else -> "TechFix"
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor =
                        MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor =
                        MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        bottomBar = {
            NavigationBar {

                // Daily Tasks tab
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.List,
                            contentDescription = "Daily Tasks"
                        )
                    },
                    label = {
                        Text("Tasks")
                    }
                )

                // Google Map tab
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTaskId = null
                        selectedTab = 1
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = "Google Map"
                        )
                    },
                    label = {
                        Text("Map")
                    }
                )

                // Add Task tab
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.AddCircle,
                            contentDescription = "Add Task"
                        )
                    },
                    label = {
                        Text("Add Task")
                    }
                )
            }
        }
    ) { paddingValues ->

        when (selectedTab) {

            // Screen 1: Daily Task List
            0 -> {
                TaskListScreen(
                    tasks = tasks,
                    onTaskComplete = onTaskComplete,
                    onViewMap = { taskId ->
                        selectedTaskId = taskId
                        selectedTab = 1
                    },
                    modifier = Modifier.padding(paddingValues)
                )
            }

            // Screen 2: Google Map
            1 -> {
                MapScreen(
                    tasks = tasks,
                    selectedTaskId = selectedTaskId,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            // Screen 3: Add New Task
            2 -> {
                TaskEntryScreen(
                    onSaveTask = {
                            clientName,
                            address,
                            description,
                            latitude,
                            longitude ->

                        // Save through MainActivity -> ViewModel
                        onAddTask(
                            clientName,
                            address,
                            description,
                            latitude,
                            longitude
                        )

                        // Return to Daily Tasks
                        selectedTab = 0
                    },
                    onCancel = {
                        selectedTab = 0
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
        }
    }
}
