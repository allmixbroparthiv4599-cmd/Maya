package com.chulbuli.companion.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChatScreen(messages: List<String>, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(8.dp)) {
        messages.forEach { msg ->
            Text(text = msg, modifier = Modifier.padding(vertical = 4.dp))
        }
    }
}
