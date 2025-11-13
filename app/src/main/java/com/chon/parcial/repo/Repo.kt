package com.chon.parcial.repo

import com.chon.parcial.data.Asset   // <--- IMPORT NECESARIO

interface Repo {
    suspend fun getAssetsOnline(): List<Asset>

    suspend fun getAssetDetailOnline(id: String): Asset

    suspend fun saveOffline(list: List<Asset>)

    suspend fun getCachedAssets(): Pair<List<Asset>, Long>?

    suspend fun getCachedAsset(id: String): Pair<Asset, Long>?
}
