package com.chon.parcial.data

import io.ktor.client.call.body
import io.ktor.client.request.get

class CoinCapRemoteDataSource(
    private val client: io.ktor.client.HttpClient = Ktor.client
) {

    private val baseUrl = "https://api.coincap.io/v2"

    suspend fun getAssets(): AssetsResponseDto {
        return client.get("$baseUrl/assets").body()
    }

    suspend fun getAssetDetail(id: String): AssetDetailResponseDto {
        return client.get("$baseUrl/assets/$id").body()
    }
}
