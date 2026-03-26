package com.example.tm_z1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen(onBack: () -> Unit) {
    val screenModifier = Modifier
        .fillMaxSize()
        .padding(24.dp)

    Column(
        modifier = screenModifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text="O aplikacji", style=MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        Text("Aplikacja kalkulatora z dwoma trybami: prostym i zaawansowanym")
        Spacer(Modifier.height(24.dp))
        Text("Autor: Klaudiusz Tamioła 251234", style=MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) { Text("Wstecz") }
    }
}