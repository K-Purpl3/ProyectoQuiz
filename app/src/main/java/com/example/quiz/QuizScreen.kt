package com.example.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun QuizScreen(viewModel: QuizViewModel = viewModel()) {

    val currentIndex by viewModel.currentQuestionIndex.collectAsState()
    val score by viewModel.score.collectAsState()
    val finished by viewModel.isFinished.collectAsState()

    if (finished) {
        QuizFinishedScreen(score, viewModel)
        return
    }

    val question = viewModel.getCurrentQuestion()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Pregunta ${currentIndex + 1}",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = question.text,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(24.dp))

        question.options.forEachIndexed { index, option ->
            Button(
                onClick = { viewModel.answerQuestion(index) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Text(option)
            }
        }
    }
}

@Composable
fun QuizFinishedScreen(score: Int, viewModel: QuizViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Quiz Finalizado",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Puntuación: $score",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(30.dp))

        Button(onClick = { viewModel.restart() }) {
            Text("Reiniciar")
        }
    }
}
