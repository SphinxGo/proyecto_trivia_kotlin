package com.example.app_kotlin.trivia

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class QuizState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedIndex: Int? = null,
    val showFeedback: Boolean = false,
    val isAnswerCorrect: Boolean? = null,
    val lives: Int = 3,
    val finished: Boolean = false
)

class QuizViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        QuizState(questions = seedQuestions())
    )

    val state: StateFlow<QuizState> = _state

    fun selectAnswer(index: Int) {
        _state.value = _state.value.copy(selectedIndex = index)
    }

    fun confirmAnswer() {

        val current = _state.value
        val question = current.questions[current.currentIndex]

        val correct = current.selectedIndex == question.correctIndex

        var lives = current.lives

        if (!correct) lives--

        val finished = lives == 0 || current.currentIndex == current.questions.lastIndex

        _state.value = current.copy(
            showFeedback = true,
            isAnswerCorrect = correct,
            lives = lives,
            finished = finished
        )
    }

    fun nextQuestion() {

        val current = _state.value

        if (current.finished) return

        _state.value = current.copy(
            currentIndex = current.currentIndex + 1,
            selectedIndex = null,
            showFeedback = false,
            isAnswerCorrect = null
        )
    }

    fun progressPercent(): Int {
        val current = _state.value
        return ((current.currentIndex + 1) * 100) / current.questions.size
    }
}