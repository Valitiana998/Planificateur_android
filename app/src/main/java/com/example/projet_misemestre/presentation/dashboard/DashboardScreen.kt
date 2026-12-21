
package com.example.projet_misemestre.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projet_misemestre.presentation.viewmodel.SubjectViewModel
import com.example.projet_misemestre.presentation.viewmodel.TaskViewModel

@Composable
fun DashboardScreen(
    subjectViewModel: SubjectViewModel,
    taskViewModel: TaskViewModel
) {
    val subjects by subjectViewModel.subjects.collectAsState()
    val tasks by taskViewModel.tasks.collectAsState()
    val pendingTasks by taskViewModel.pendingTasks.collectAsState()
    val completedCount by taskViewModel.completedTasksCount.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "StudyPlanner",
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text = "Organise tes études efficacement !",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DashboardCard(
                    title = "Matières",
                    value = subjects.size.toString(),
                    modifier = Modifier.weight(1f)
                )

                DashboardCard(
                    title = "Tâches",
                    value = tasks.size.toString(),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DashboardCard(
                    title = "Terminées",
                    value = completedCount.toString(),
                    modifier = Modifier.weight(1f)
                )

                DashboardCard(
                    title = "En attente",
                    value = pendingTasks.size.toString(),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Text(
                text = "Mes tâches en attente",
                style = MaterialTheme.typography.titleLarge
            )
        }

        if (pendingTasks.isEmpty()) {
            item {
                Text(
                    text = "Aucune tâche en attente pour le moment.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } else {
            items(pendingTasks, key = { it.id }) { task ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        if (task.description.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = task.description,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Text(
                            text = "Durée : ${task.durationMinutes} minutes",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}
