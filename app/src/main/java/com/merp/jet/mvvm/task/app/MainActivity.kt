package com.merp.jet.mvvm.task.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.merp.jet.mvvm.task.app.data.database.TaskDatabase
import com.merp.jet.mvvm.task.app.data.repository.TaskRepository
import com.merp.jet.mvvm.task.app.ui.screens.TaskScreen
import com.merp.jet.mvvm.task.app.ui.theme.MVVMTaskAppTheme
import com.merp.jet.mvvm.task.app.viewmodel.TaskViewModel
import com.merp.jet.mvvm.task.app.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = TaskDatabase.getDatabase(this)
        val repository = TaskRepository(database.taskDao())

        setContent {
            MVVMTaskAppTheme {
                val taskViewModel: TaskViewModel = viewModel(
                    factory = TaskViewModelFactory(repository)
                )
                TaskScreen(taskViewModel)
            }
        }
    }
}