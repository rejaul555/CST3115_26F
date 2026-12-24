
package com.example.techfix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.techfix.data.local.TechFixDatabase
import com.example.techfix.data.repository.TaskRepository
import com.example.techfix.ui.screens.TechFixHomeScreen
import com.example.techfix.viewmodel.TaskViewModel
import com.example.techfix.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {

    // Initialize Room database
    private val database by lazy {
        TechFixDatabase.getDatabase(applicationContext)
    }

    // Initialize repository
    private val taskRepository by lazy {
        TaskRepository(database.taskDao())
    }

    // Initialize ViewModel
    private val taskViewModel: TaskViewModel by viewModels {
        TaskViewModelFactory(taskRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                val tasks by taskViewModel.tasks
                    .collectAsState(initial = emptyList())

                // Insert sample tasks if database is empty
                LaunchedEffect(Unit) {
                    taskRepository.seedSampleTasksIfEmpty()
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    TechFixHomeScreen(
                        tasks = tasks,

                        onTaskComplete = { taskId ->
                            taskViewModel.markTaskComplete(taskId)
                        },

                        onAddTask = {
                                clientName,
                                address,
                                description,
                                latitude,
                                longitude ->

                            taskViewModel.addTask(
                                clientName,
                                address,
                                description,
                                latitude,
                                longitude
                            )
                        }
                    )
                }
            }
        }
    }
}
