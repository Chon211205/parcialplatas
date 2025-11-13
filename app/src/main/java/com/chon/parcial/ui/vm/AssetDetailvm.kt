package com.chon.parcial.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chon.parcial.data.Asset
import com.chon.parcial.repo.Repo
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

sealed interface AssetDetailState {
    object Loading : AssetDetailState

    data class Success(
        val asset: Asset,
        val info: String?
    ) : AssetDetailState

    data class Error(val msg: String) : AssetDetailState
}

class AssetDetailvm(
    private val repo: Repo,
    private val id: String
) : ViewModel() {

    var state: AssetDetailState = AssetDetailState.Loading
        private set

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            state = AssetDetailState.Loading

            try {

                val onlineAsset = repo.getAssetDetailOnline(id)

                state = AssetDetailState.Success(
                    asset = onlineAsset,
                    info = "Viendo data más reciente"
                )

            } catch (e: Exception) {

                val cached = repo.getCachedAsset(id)

                if (cached != null) {
                    val (asset, time) = cached
                    val formatted = format(time)

                    state = AssetDetailState.Success(
                        asset = asset,
                        info = "Viendo data del $formatted"
                    )

                } else {

                    state = AssetDetailState.Error("No hay internet ni datos guardados")
                }
            }
        }
    }

    private fun format(ms: Long): String =
        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            .format(Date(ms))
}
