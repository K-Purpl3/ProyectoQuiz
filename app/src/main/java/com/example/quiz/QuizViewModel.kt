package com.example.quiz

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuizViewModel : ViewModel() {

    private val questions = listOf(
        Question(
            "¿Cuál es la capital de Francia?",
            listOf("Madrid", "París", "Roma", "Berlín"),
            1
        ),
        Question(
            "¿Cuál es el planeta más grande?",
            listOf("Tierra", "Marte", "Júpiter", "Saturno"),
            2
        ),
        Question(
            "¿Cuántos continentes hay?",
            listOf("5", "6", "7", "8"),
            2
        )
    )

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex = _currentQuestionIndex.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score = _score.asStateFlow()

    private val _isFinished = MutableStateFlow(false)
    val isFinished = _isFinished.asStateFlow()

    fun getCurrentQuestion(): Question = questions[currentQuestionIndex.value]

    fun answerQuestion(selectedIndex: Int) {
        val question = getCurrentQuestion()
        if (selectedIndex == question.correctIndex) {
            _score.value += 1
        }

        if (_currentQuestionIndex.value == questions.lastIndex) {
            _isFinished.value = true
        } else {
            _currentQuestionIndex.value += 1
        }
    }

    fun restart() {
        _currentQuestionIndex.value = 0
        _score.value = 0
        _isFinished.value = false
    }
}
