package com.chon.parcial.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.chon.parcial.data.Asset
import com.chon.parcial.ui.vm.AssetListState

@Composable
fun AssetListScreen(
    state: AssetListState,
    onRetry: () -> Unit,
    onSave: () -> Unit,
    onClick: (String) -> Unit
) {
    when (state) {

        is AssetListState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is AssetListState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = state.msg)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onRetry) { Text("Reintentar") }
                }
            }
        }

        is AssetListState.Success -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "CryptoTracker",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Button(onClick = onSave) {
                        Text("Ver offline")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                state.indicator?.let {
                    Text(text = it, style = MaterialTheme.typography.bodyMedium)
                }

                state.lastSaved?.let {
                    Text(text = it, style = MaterialTheme.typography.bodySmall)
                }

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(state.list) { asset ->
                        AssetItem(
                            asset = asset,
                            onClick = { onClick(asset.id) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun AssetItem(
    asset: Asset,
    onClick: () -> Unit
) {
    val change = asset.changePercent24Hr ?: 0.0
    val color = if (change >= 0) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.error

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(asset.name, fontWeight = FontWeight.Bold)
                    Text(asset.symbol, style = MaterialTheme.typography.bodySmall)
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text("$${asset.priceUsd ?: 0.0}")
                    Text(
                        String.format("%.2f%%", change),
                        color = color
                    )
                }
            }
        }
    }
}
