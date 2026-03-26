package com.example.tm_z1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StartScreen(
    onSimple: () -> Unit,
    onAdvanced: () -> Unit,
    onAbout: () -> Unit,
    onExit: () -> Unit,
) {
    val screenModifier = Modifier
        .fillMaxSize()
        .padding(24.dp)

    Column(
        modifier = screenModifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Kalkulator", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(24.dp))

        Button(onClick = onSimple) { Text("Kalkulator prosty") }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onAdvanced) { Text("Kalkulator zaawansowany") }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onAbout) { Text("Informacje o apliakcji") }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onExit) { Text("Zamknij aplikację") }
    }
}