package com.example.app_kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.app_kotlin.trivia.*

class TriviaAppActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel: QuizViewModel = viewModel()
            val state by viewModel.state.collectAsState()

            val question = state.questions[state.currentIndex]

            Column(modifier = Modifier.padding(16.dp)) {

                Text("Vidas: ${state.lives}")

                Spacer(modifier = Modifier.height(10.dp))

                Text(question.text)

                Spacer(modifier = Modifier.height(20.dp))

                question.options.forEachIndexed { index, option ->

                    Row {

                        RadioButton(
                            selected = state.selectedIndex == index,
                            onClick = { viewModel.selectAnswer(index) }
                        )

                        Text(option)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                if (state.showFeedback) {

                    Text(
                        if (state.isAnswerCorrect == true)
                            "✅ Correcto"
                        else
                            "❌ Incorrecto"
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        if (!state.showFeedback)
                            viewModel.confirmAnswer()
                        else
                            viewModel.nextQuestion()

                    },
                    enabled = state.selectedIndex != null || state.showFeedback,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    if (state.showFeedback && state.currentIndex == state.questions.lastIndex)
                        Text("Ver resultados")
                    else
                        Text("Confirmar")
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text("Porcentaje avance: ${viewModel.progressPercent()}%")
            }
        }
    }
}