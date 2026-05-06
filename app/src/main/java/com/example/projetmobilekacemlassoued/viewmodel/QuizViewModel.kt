package com.example.projetmobilekacemlassoued.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetmobilekacemlassoued.data.Category
import com.example.projetmobilekacemlassoued.data.Difficulty
import com.example.projetmobilekacemlassoued.data.Question
import com.example.projetmobilekacemlassoued.data.QuizData
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val currentQuestions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val timeLeft: Int = 0,
    val difficulty: Difficulty = Difficulty.MEDIUM,
    val isGameOver: Boolean = false,
    val selectedCategory: Category? = null,
    val lastAnswerCorrect: Boolean? = null
)

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    fun selectCategory(category: Category) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectDifficulty(difficulty: Difficulty) {
        _uiState.update { it.copy(difficulty = difficulty) }
    }

    fun startQuiz() {
        val questions = when (_uiState.value.selectedCategory?.id) {
            1 -> QuizData.romanQuestions.shuffled().take(10)
            else -> QuizData.romanQuestions.shuffled().take(10) // Fallback
        }
        
        _uiState.update { 
            it.copy(
                currentQuestions = questions,
                currentQuestionIndex = 0,
                score = 0,
                isGameOver = false,
                lastAnswerCorrect = null,
                timeLeft = it.difficulty.seconds
            )
        }
        startTimer()
    }

    private fun startTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(timeLeft = it.difficulty.seconds) }
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeft > 0) {
                delay(1000)
                _uiState.update { it.copy(timeLeft = it.timeLeft - 1) }
            }
            // Time up - move to next question or end
            onAnswerSelected(-1) 
        }
    }

    fun onAnswerSelected(index: Int) {
        timerJob?.cancel()
        
        val currentState = _uiState.value
        val currentQuestion = currentState.currentQuestions[currentState.currentQuestionIndex]
        val isCorrect = index == currentQuestion.correctAnswerIndex
        
        val newScore = if (isCorrect) {
            currentState.score + currentState.difficulty.points
        } else {
            currentState.score
        }

        _uiState.update { it.copy(lastAnswerCorrect = isCorrect, score = newScore) }

        viewModelScope.launch {
            delay(1000) // Show feedback for 1 second
            
            if (currentState.currentQuestionIndex < currentState.currentQuestions.size - 1) {
                _uiState.update { 
                    it.copy(
                        currentQuestionIndex = it.currentQuestionIndex + 1,
                        lastAnswerCorrect = null
                    )
                }
                startTimer()
            } else {
                _uiState.update { it.copy(isGameOver = true) }
            }
        }
    }

    fun resetQuiz() {
        _uiState.update { QuizUiState() }
    }
}
