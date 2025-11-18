package com.luisp.myapplication.ui.analysis

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.luisp.myapplication.data.Student
import java.text.DecimalFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalysisScreen(viewModel: AnalysisViewModel) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Analisis de Datos") }) }) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 8.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 8.dp)
        ) {
            item {
                SummaryCard(
                    average = state.averageScore,
                    lagStudent = state.biggestLagStudent
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Top 3 Insanos del Grupo",
                    style = MaterialTheme.typography.titleLarge
                )
                Divider(Modifier.padding(vertical = 4.dp))
            }

            state.top3ByGroup.forEach { (group, topStudents) ->
                item(key = "group-$group") {
                    Text(
                        "GRUPO: $group",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                    )
                }
                items(topStudents, key = { it.id }) { student ->
                    TopStudentItem(student = student)
                    if (topStudents.last() != student) {
                        Divider(Modifier.padding(start = 8.dp))
                    }
                }
                item { Spacer(modifier = Modifier.height(8.dp)) }
            }
        }
    }
}

@Composable
fun SummaryCard(average: Double, lagStudent: Student?) {
    val df = DecimalFormat("#.##")
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 0.dp
    ) {
        Column(Modifier.padding(12.dp)) {
            Text("Promedio General:", style = MaterialTheme.typography.titleMedium)
            Text(
                df.format(average),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text("Mas Burro:", style = MaterialTheme.typography.titleMedium)
            if (lagStudent != null) {
                Text(
                    text = "${lagStudent.name} ${lagStudent.lastName}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text("Puntaje mas bajo: ${lagStudent.score}", style = MaterialTheme.typography.bodyMedium)
            } else {
                Text("No hay suficientes datos.", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun TopStudentItem(student: Student) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        Text(
            text = "${student.name} ${student.lastName}",
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Puntaje: ${student.score}",
            color = MaterialTheme.colorScheme.secondary
        )
    }
}