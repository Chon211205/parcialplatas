package com.chon.parcial.repo

import com.chon.parcial.data.Asset
import com.chon.parcial.data.AssetDto
import com.chon.parcial.data.CoinCapRemoteDataSource
import com.chon.parcial.data.CriptoDataStore
import com.chon.parcial.data.toDomain
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RepoImpl(
    private val remote: CoinCapRemoteDataSource,
    private val local: CriptoDataStore
) : Repo {

    // -----------------------------------------
    // GET ASSETS ONLINE
    // -----------------------------------------
    override suspend fun getAssetsOnline(): List<Asset> = withContext(Dispatchers.IO) {

        val response = remote.getAssets()

        // AQUÍ estaba tu error: response.data.map
        response.data.map { dto ->
            dto.toDomain()
        }
    }

    // -----------------------------------------
    // GET ASSET DETAIL ONLINE
    // -----------------------------------------
    override suspend fun getAssetDetailOnline(id: String): Asset =
        withContext(Dispatchers.IO) {

            val response = remote.getAssetDetail(id)

            // AQUÍ también estaba tu error: response.data
            response.data.toDomain()
        }

    // -----------------------------------------
    // SAVE OFFLINE
    // -----------------------------------------
    override suspend fun saveOffline(list: List<Asset>) =
        withContext(Dispatchers.IO) {
            local.saveAll(list)
        }

    // -----------------------------------------
    // GET OFFLINE LIST
    // -----------------------------------------
    override suspend fun getCachedAssets(): Pair<List<Asset>, Long>? =
        withContext(Dispatchers.IO) {
            local.loadAll()
        }

    // -----------------------------------------
    // GET OFFLINE DETAIL
    // -----------------------------------------
    override suspend fun getCachedAsset(id: String): Pair<Asset, Long>? =
        withContext(Dispatchers.IO) {
            local.loadOne(id)
        }
}
