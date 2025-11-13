package com.chon.parcial.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.chon.parcial.data.Asset

@Composable
fun AssetItem(
    asset: Asset,
    onClick: () -> Unit
) {
    val change = asset.changePercent24Hr ?: 0.0
    val changeColor = if (change >= 0) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.error
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Text(text = asset.name, fontWeight = FontWeight.Bold)
                    Text(
                        text = asset.symbol,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$" + (asset.priceUsd ?: 0.0),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = String.format("%.2f%%", change),
                        color = changeColor
                    )
                }
            }
        }
    }
}
