package com.example.myapplicationlab1.ui.screens.subScreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PredictionMainScreen(onNext: () -> Unit) {
    var counter by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Головний екран гороскопу", color = Color.DarkGray)
        Text("Лічильник (remember): $counter")

        Button(onClick = { counter++ }) {
            Text("Додати")
        }

        Button(
            onClick = onNext,
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("Передбачення на сьогодні")
        }
    }
}
