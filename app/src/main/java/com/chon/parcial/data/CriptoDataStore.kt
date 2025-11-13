package com.chon.parcial.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json

private val Context.dataStore by preferencesDataStore("crypto_cache")

class CriptoDataStore(private val context: Context) {

    private val KEY_LIST = stringPreferencesKey("assets_json")
    private val KEY_TIME = longPreferencesKey("assets_saved_time")

    suspend fun saveAll(list: List<Asset>) {
        val json = Json.encodeToString(list)

        context.dataStore.edit { prefs ->
            prefs[KEY_LIST] = json
            prefs[KEY_TIME] = System.currentTimeMillis()
        }
    }

    suspend fun loadAll(): Pair<List<Asset>, Long>? {
        val prefs = context.dataStore.data.first()

        val json = prefs[KEY_LIST] ?: return null
        val time = prefs[KEY_TIME] ?: return null

        val list = Json.decodeFromString<List<Asset>>(json)
        return list to time
    }


    suspend fun loadOne(id: String): Pair<Asset, Long>? {
        val (list, time) = loadAll() ?: return null
        val asset = list.find { it.id == id } ?: return null
        return asset to time
    }
}
