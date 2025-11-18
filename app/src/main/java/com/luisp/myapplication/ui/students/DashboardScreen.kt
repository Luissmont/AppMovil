package com.luisp.myapplication.ui.students

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.luisp.myapplication.data.Student

object StudentRoutes {
    const val DASHBOARD = "dashboard"
    const val ADD_EDIT = "add_edit/{studentId}"
    fun createAddEditRoute(id: Int = 0) = "add_edit/$id"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: StudentsViewModel
) {
    val students by viewModel.students.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Listado Estudiantes") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(StudentRoutes.createAddEditRoute()) }) {
                Text("ADD")
            }
        }
    ) { padding ->
        if (students.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay estudiantes.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
            ) {
                items(students, key = { it.id }) { student ->
                    StudentItem(
                        student = student,
                        onEdit = { navController.navigate(StudentRoutes.createAddEditRoute(it.id)) },
                        onDelete = { viewModel.deleteStudent(it) }
                    )
                    Spacer(modifier = Modifier.height(1.dp))
                }
            }
        }
    }
}

@Composable
fun StudentItem(
    student: Student,
    onEdit: (Student) -> Unit,
    onDelete: (Student) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onEdit(student) },
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${student.name} ${student.lastName}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("Grado: ${student.grade} / Grupo: ${student.group}", style = MaterialTheme.typography.bodySmall)
            }
            Text(
                text = "Puntaje: ${student.score}",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            IconButton(onClick = { onDelete(student) }) {
                Icon(Icons.Default.Close, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}