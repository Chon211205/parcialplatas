package com.chon.parcial.data

fun AssetDto.toDomain(): Asset =
    Asset(
        id = id,
        name = name,
        symbol = symbol,
        priceUsd = priceUsd?.toDoubleOrNull(),
        changePercent24Hr = changePercent24Hr?.toDoubleOrNull(),
        supply = supply?.toDoubleOrNull(),
        maxSupply = maxSupply?.toDoubleOrNull(),
        marketCapUsd = marketCapUsd?.toDoubleOrNull()
    )
