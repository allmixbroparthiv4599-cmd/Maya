package com.chulbuli.companion.vault

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CreativeVaultScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(12.dp)) {
        Text("Creative Vault")
        Text("Yahan Maya ke notes aur ideas save honge.")
    }
}
