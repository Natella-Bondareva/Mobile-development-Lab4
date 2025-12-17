package com.example.myapplicationlab1.ui.screens.subScreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PredictionDetailsScreen(onBack: () -> Unit) {

    val predictions = listOf(
        "Якщо не хочете серйозних потрясінь, проаналізуйте ваше ставлення до власної особистості.",
        "Якщо чогось дійсно хочеш, то весь всесвіт сприятиме виконанню бажання.",
        "Вам, нарешті, вдасться відімкнути заржавілий замок.",
        "Посмішка – це Ваша перепустка у серця інших, посміхайтеся частіше – це Вам личить.",
        "Якщо не хочеться нічого робити, повертайся додому і побудь котиком."
    )

    val randomPrediction = rememberSaveable {
        predictions.random()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Ваше передбачення на сьогодні ✨",
            color = Color.DarkGray
        )

        Text(
            text = randomPrediction,
            modifier = Modifier.padding(top = 16.dp),
            color = Color(0xFF444444)
        )

        Button(
            onClick = onBack,
            modifier = Modifier.padding(top = 32.dp)
        ) {
            Text("Назад")
        }
    }
}

