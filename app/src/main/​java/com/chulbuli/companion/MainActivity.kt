package com.chulbuli.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.chulbuli.companion.intents.SafeIntentGuard
import com.chulbuli.companion.memory.CompanionDbHelper
import com.chulbuli.companion.memory.MemoryStore
import com.chulbuli.companion.persona.MoodEngine

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dbHelper = CompanionDbHelper(this)
        val memoryStore = MemoryStore(dbHelper)
        val moodEngine = MoodEngine()
        val intentGuard = SafeIntentGuard()

        setContent {
            MaterialTheme {
                MayaHomeScreen(
                    memoryStore = memoryStore,
                    moodEngine = moodEngine,
                    intentGuard = intentGuard
                )
            }
        }
    }
}

@Composable
fun MayaHomeScreen(
    memoryStore: MemoryStore,
    moodEngine: MoodEngine,
    intentGuard: SafeIntentGuard
) {
    var inputText by remember { mutableStateOf("") }
    val history = remember {
        mutableStateListOf(
            "Maya: Kem chho! Hu Maya — Gujarati, Hindi ya Hinglish me bolo."
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Maya Companion") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(history) { line ->
                    Surface(tonalElevation = 2.dp) {
                        Text(
                            text = line,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Maya se kuch poocho...") }
                )
                Button(onClick = {
                    val msg = inputText.trim()
                    if (msg.isNotEmpty()) {
                        history.add("Tum: $msg")
                        memoryStore.saveNote("chat", msg)

                        val reply = if (!intentGuard.isSafe(msg)) {
                            "Maya: Ye request safe nahi lagti, thoda alag tareeke se pucho."
                        } else {
                            moodEngine.replyFor(msg)
                        }
                        history.add(reply)
                        inputText = ""
                    }
                }) {
                    Text("Send")
                }
            }
        }
    }
}
