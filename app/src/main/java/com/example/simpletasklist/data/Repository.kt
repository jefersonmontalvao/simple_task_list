package com.example.simpletasklist.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class Repository(private val context: Context) {

    fun getKey(name: String): Preferences.Key<Set<String>> = stringSetPreferencesKey(name)

    fun readList(key: Preferences.Key<Set<String>>): Flow<List<String>> {
        val flowList: Flow<List<String>> = context.dataStore.data.map { preferences ->
            preferences[key]?.toList() ?: emptyList()
        }
        return flowList
    }

    suspend fun writeList(stringList: List<String>, key: Preferences.Key<Set<String>>) {
        context.dataStore.edit { preferences ->
            preferences[key] = stringList.toSet()
        }
    }
}
