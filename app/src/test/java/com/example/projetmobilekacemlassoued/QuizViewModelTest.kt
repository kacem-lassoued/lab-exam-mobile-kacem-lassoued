package com.example.projetmobilekacemlassoued

import com.example.projetmobilekacemlassoued.data.Difficulty
import com.example.projetmobilekacemlassoued.data.QuizData
import com.example.projetmobilekacemlassoued.viewmodel.QuizViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class QuizViewModelTest {

    private lateinit var viewModel: QuizViewModel

    @Before
    fun setup() {
        viewModel = QuizViewModel()
    }

    @Test
    fun `initial state is correct`() {
        val state = viewModel.uiState.value
        assertEquals(0, state.score)
        assertEquals(0, state.currentQuestionIndex)
        assertEquals(false, state.isGameOver)
    }

    @Test
    fun `selecting difficulty updates state`() {
        viewModel.selectDifficulty(Difficulty.HARD)
        assertEquals(Difficulty.HARD, viewModel.uiState.value.difficulty)
    }

    @Test
    fun `starting quiz populates questions`() {
        viewModel.selectCategory(QuizData.categories[0])
        viewModel.startQuiz()
        val state = viewModel.uiState.value
        assertEquals(10, state.currentQuestions.size)
        assertEquals(0, state.currentQuestionIndex)
    }

    @Test
    fun `correct answer increases score`() {
        viewModel.selectCategory(QuizData.categories[0])
        viewModel.selectDifficulty(Difficulty.EASY) // 10 points
        viewModel.startQuiz()
        
        val correctIndex = viewModel.uiState.value.currentQuestions[0].correctAnswerIndex
        viewModel.onAnswerSelected(correctIndex)
        
        // Wait a bit for the delay in viewModel if necessary, 
        // but since we check score immediately after update in the same flow usually
        // Actually onAnswerSelected updates score immediately then delays to change index.
        assertEquals(10, viewModel.uiState.value.score)
    }

    @Test
    fun `wrong answer does not increase score`() {
        viewModel.selectCategory(QuizData.categories[0])
        viewModel.startQuiz()
        
        val correctIndex = viewModel.uiState.value.currentQuestions[0].correctAnswerIndex
        val wrongIndex = (correctIndex + 1) % 4
        
        viewModel.onAnswerSelected(wrongIndex)
        assertEquals(0, viewModel.uiState.value.score)
    }
}
