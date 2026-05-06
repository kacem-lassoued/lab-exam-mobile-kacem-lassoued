package com.example.projetmobilekacemlassoued.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetmobilekacemlassoued.data.Difficulty
import com.example.projetmobilekacemlassoued.ui.theme.OliveGreen
import com.example.projetmobilekacemlassoued.ui.theme.SunYellow
import com.example.projetmobilekacemlassoued.ui.theme.BrightOrange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultyScreen(
    onDifficultySelected: (Difficulty) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Choose Difficulty") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            DifficultyButton(
                text = "Easy",
                color = OliveGreen,
                description = "20s per question • 10 pts",
                onClick = { onDifficultySelected(Difficulty.EASY) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            DifficultyButton(
                text = "Medium",
                color = SunYellow,
                description = "15s per question • 20 pts",
                onClick = { onDifficultySelected(Difficulty.MEDIUM) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            DifficultyButton(
                text = "Hard",
                color = BrightOrange,
                description = "10s per question • 30 pts",
                onClick = { onDifficultySelected(Difficulty.HARD) }
            )
        }
    }
}

@Composable
fun DifficultyButton(
    text: String,
    color: Color,
    description: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = if (color == SunYellow) Color.Black else Color.White
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = text, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = description, fontSize = 12.sp)
        }
    }
}
