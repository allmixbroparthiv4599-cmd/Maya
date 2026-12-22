package com.chulbuli.companion.memory

import android.content.ContentValues

class MemoryStore(private val dbHelper: CompanionDbHelper) {
    fun saveNote(category: String, content: String) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("category", category)
            put("content", content)
            put("created_at", System.currentTimeMillis())
        }
        db.insert("notes", null, values)
    }
}
