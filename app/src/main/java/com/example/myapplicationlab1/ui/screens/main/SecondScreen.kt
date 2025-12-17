package com.example.myapplicationlab1.ui.screens.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplicationlab1.viewmodels.ZodiacViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import com.example.myapplicationlab1.data.db.AppDatabase
import com.example.myapplicationlab1.data.entity.ZodiacEntity
import com.example.myapplicationlab1.viewmodels.ZodiacListItem
import com.example.myapplicationlab1.viewmodels.ZodiacViewModelFactory


@Composable
fun SecondScreen() {
    val context = LocalContext.current

    val db = remember {
        AppDatabase.getInstance(context)
    }

    val viewModel: ZodiacViewModel = viewModel(
        factory = ZodiacViewModelFactory(
            zodiacDao = db.zodiacDao(),
            predictionDao = db.predictionDao()
        )
    )

    ZodiacListScreen(viewModel = viewModel)
    //ZodiacListScreen();
//    val navController = rememberNavController()
//
//    NavHost(
//        navController = navController,
//        startDestination = "zodiac_list"
//    ) {
//
//        composable("zodiac_list") {
//            ZodiacListScreen(
//                onSignClick = { signName ->
//                    navController.navigate("prediction/$signName")
//                },
//                onBack = {
//                    // якщо потрібно повернутися у головну навігацію
//                }
//            )
//        }
//
//        composable("prediction/{sign}") { backStackEntry ->
//            val sign = backStackEntry.arguments?.getString("sign") ?: ""
//
//            PredictionScreen(
//                zodiac = sign,
//                onBack = { navController.popBackStack() }
//            )
//        }
//    }
}

//
//@Composable
//fun ZodiacItem(sign: ZodiacSign) {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(12.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(
//            text = sign.emoji,
//            modifier = Modifier.padding(end = 12.dp),
//            fontSize = 28.sp
//        )
//        Column {
//            Text(text = sign.name, fontSize = 20.sp)
//            Text(text = sign.dateRange, fontSize = 14.sp, color = Color.Gray)
//        }
//    }
//}
//
//@Composable
//fun PredictionItem(zodiac: String, text: String) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Text("$zodiac:", fontSize = 26.sp)
//        Spacer(Modifier.height(12.dp))
//        Text(text = text, fontSize = 20.sp, textAlign = TextAlign.Center)
//
//        Spacer(Modifier.height(20.dp))
//
//        }
//    }
//
//
//@Composable
//fun ZodiacListScreen(
//    viewModel: ZodiacViewModel = viewModel(),
//
//) {
//    Column(modifier = Modifier.fillMaxSize()) {
//
//        Text(
//            text = "Оберіть свій знак зодіаку",
//            modifier = Modifier.padding(32.dp),
//            fontSize = 22.sp
//        )
//
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(8.dp)
//        ) {
//            items(viewModel.signs) { sign ->
//                when (sign) {
//                    is ZodiacSign -> ZodiacItem(sign = sign)
//                    is Prediction -> PredictionItem(sign.zodiac, sign.text)
//
//                }
//            }
//        }
//    }
//}

//@Composable
//fun PredictionScreen(
//    zodiac: String,
//    viewModel: ZodiacViewModel = viewModel(),
//    onBack: () -> Unit
//) {
//    val prediction = remember { viewModel.getRandomPrediction() }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Text("$zodiac:", fontSize = 26.sp)
//        Spacer(Modifier.height(12.dp))
//        Text(prediction, fontSize = 20.sp, textAlign = TextAlign.Center)
//
//        Spacer(Modifier.height(20.dp))
//        Button(onClick = onBack) {
//            Text("Назад")
//        }
//    }
//}
@Composable
fun ZodiacListScreen(viewModel: ZodiacViewModel = viewModel()) {
    val items by viewModel.items.collectAsState()
    val date by viewModel.selectedDate.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Button(onClick = { viewModel.prevDay() }) { Text("<") }
            Text(date.toString(), fontSize = 18.sp)
            Button(onClick = { viewModel.nextDay() }) { Text(">") }
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(items) { item ->
                when (item) {
                    is ZodiacListItem.ZodiacItem -> ZodiacRow(item.zodiac)
                    is ZodiacListItem.PredictionItem -> PredictionRow(item.zodiacName, item.text)
                    is ZodiacListItem.EmptyPredictionItem -> EmptyPredictionRow(item.zodiacName)
                }
            }
        }
    }
}

@Composable
fun ZodiacRow(zodiac: ZodiacEntity) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(zodiac.emoji, fontSize = 28.sp, modifier = Modifier.padding(end = 12.dp))
        Column {
            Text(zodiac.name, fontSize = 20.sp)
            Text(zodiac.dateRange, fontSize = 14.sp, color = Color.Gray)
        }
    }
}

@Composable
fun PredictionRow(zodiacName: String, text: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Прогноз для $zodiacName:", fontSize = 18.sp)
        Text(text, fontSize = 16.sp)
    }
}

@Composable
fun EmptyPredictionRow(zodiacName: String) {
    Text("На $zodiacName прогнозу немає", modifier = Modifier.padding(16.dp), color = Color.Gray)
}


