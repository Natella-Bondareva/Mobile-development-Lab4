package com.example.myapplicationlab1.ui.screens.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplicationlab1.data.db.AppDatabase
import com.example.myapplicationlab1.data.entity.PredictionEntity
import com.example.myapplicationlab1.viewmodels.ManagePredictionsViewModel
import com.example.myapplicationlab1.viewmodels.ManagePredictionsViewModelFactory

import com.example.myapplicationlab1.viewmodels.ZodiacListItem
import java.time.LocalDate
@Composable
fun ThirdScreen() {

    val context = LocalContext.current
    val db = remember { AppDatabase.getInstance(context) }

    val viewModel: ManagePredictionsViewModel = viewModel(
        factory = ManagePredictionsViewModelFactory(
            db.zodiacDao(),
            db.predictionDao()
        )
    )

    val selectedZodiacId by viewModel.selectedZodiacId.collectAsState()

    if (selectedZodiacId == null) {
        ZodiacSelectScreen(viewModel)
    } else {
        PredictionListScreen(viewModel)
    }
}
@Composable
fun ZodiacSelectScreen(viewModel: ManagePredictionsViewModel) {

    val zodiacs by viewModel.zodiacs.collectAsState(emptyList())

    Column {
        Text(
            "Select zodiac",
            modifier = Modifier.padding(16.dp),
            fontSize = 22.sp
        )

        LazyColumn {
            items(zodiacs) { zodiac ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.selectZodiac(zodiac.id)
                        }
                        .padding(12.dp)
                ) {
                    Text(zodiac.emoji, fontSize = 26.sp)
                    Spacer(Modifier.width(12.dp))
                    Text(zodiac.name, fontSize = 18.sp)
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PredictionListScreen(viewModel: ManagePredictionsViewModel) {

    val predictions by viewModel.predictions.collectAsState(emptyList())
    var newText by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Predictions") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.clearSelectedZodiac() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            // Дата для передбачення
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { selectedDate = selectedDate.minusDays(1) }) {
                    Text("◀")
                }

                Text(
                    text = selectedDate.toString(),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )

                IconButton(onClick = { selectedDate = selectedDate.plusDays(1) }) {
                    Text("▶")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Введення нового передбачення
            OutlinedTextField(
                value = newText,
                onValueChange = { newText = it },
                label = { Text("New prediction") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.addPrediction(newText, selectedDate)
                    newText = ""
                },
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Add")
            }

            Divider(modifier = Modifier.padding(vertical = 12.dp))

            // Список передбачень
            LazyColumn {
                items(predictions) { prediction ->
                    EditablePredictionItem(
                        prediction = prediction,
                        onUpdate = viewModel::updatePrediction,
                        onDelete = viewModel::deletePrediction
                    )
                }
            }
        }
    }
}

@Composable
fun EditablePredictionItem(
    prediction: PredictionEntity,
    onUpdate: (PredictionEntity) -> Unit,
    onDelete: (PredictionEntity) -> Unit
) {
    var edit by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf(prediction.text) }

    Card(Modifier.padding(vertical = 4.dp)) {
        Column(Modifier.padding(8.dp)) {

            Text("Date: ${prediction.date}")

            if (edit) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it }
                )

                Row {
                    TextButton(onClick = {
                        onUpdate(prediction.copy(text = text))
                        edit = false
                    }) { Text("Save") }

                    TextButton(onClick = { edit = false }) {
                        Text("Cancel")
                    }
                }
            } else {
                Text(text)

                Row {
                    TextButton(onClick = { edit = true }) {
                        Text("Edit")
                    }
                    TextButton(onClick = { onDelete(prediction) }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}
