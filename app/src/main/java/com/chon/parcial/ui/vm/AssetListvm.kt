package com.chon.parcial.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chon.parcial.data.Asset
import com.chon.parcial.repo.Repo
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

sealed interface AssetListState {

    object Loading : AssetListState

    data class Success(
        val list: List<Asset>,
        val indicator: String?,
        val lastSaved: String?,
        val source: DataSourceType
    ) : AssetListState

    data class Error(val msg: String) : AssetListState
}

enum class DataSourceType { ONLINE, OFFLINE }

class AssetListvm(
    private val repo: Repo
) : ViewModel() {

    var state: AssetListState = AssetListState.Loading
        private set

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            state = AssetListState.Loading

            try {

                val assetsOnline = repo.getAssetsOnline()

                state = AssetListState.Success(
                    list = assetsOnline,
                    indicator = "Viendo data más reciente",
                    lastSaved = getLastSavedLabel(),
                    source = DataSourceType.ONLINE
                )

            } catch (e: Exception) {


                val cached = repo.getCachedAssets()

                if (cached != null) {
                    val (list, time) = cached
                    val formatted = formatTime(time)

                    state = AssetListState.Success(
                        list = list,
                        indicator = "Viendo data del $formatted",
                        lastSaved = "Última vez guardado: $formatted",
                        source = DataSourceType.OFFLINE
                    )
                } else {
                    state = AssetListState.Error("No hay internet ni data guardada")
                }
            }
        }
    }

    fun save() {
        val current = state
        if (current !is AssetListState.Success) return

        viewModelScope.launch {
            repo.saveOffline(current.list)
            val now = formatTime(System.currentTimeMillis())

            state = current.copy(lastSaved = "Última vez guardado: $now")
        }
    }

    private suspend fun getLastSavedLabel(): String? {
        val cached = repo.getCachedAssets() ?: return null
        return "Última vez guardado: ${formatTime(cached.second)}"
    }

    private fun formatTime(ms: Long): String =
        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            .format(Date(ms))
}
