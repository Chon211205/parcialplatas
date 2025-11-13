package com.chon.parcial.data

import kotlinx.serialization.Serializable

@Serializable
data class AssetsResponseDto(
    val data: List<AssetDto>
)

@Serializable
data class AssetDetailResponseDto(
    val data: AssetDto
)

@Serializable
data class AssetDto(
    val id: String,
    val symbol: String,
    val name: String,
    val priceUsd: String? = null,
    val changePercent24Hr: String? = null,
    val supply: String? = null,
    val maxSupply: String? = null,
    val marketCapUsd: String? = null
)
