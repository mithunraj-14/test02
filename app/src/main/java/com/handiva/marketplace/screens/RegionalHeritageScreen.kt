package com.handiva.marketplace.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.CraftListCard
import com.handiva.marketplace.model.Handicraft
import com.handiva.marketplace.model.IndianRegion
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.EspressoInk
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionalHeritageScreen(
    initialRegion: IndianRegion,
    allCrafts: List<Handicraft>,
    favoriteIds: Set<String>,
    onBackClick: () -> Unit,
    onCraftClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onExploreRegionInCatalog: (IndianRegion) -> Unit,
) {
    var selectedRegion by rememberSaveable { mutableStateOf(initialRegion) }
    val regionalCrafts = allCrafts.filter { it.region == selectedRegion }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Regional Heritage",
                    style = MaterialTheme.typography.titleLarge,
                    color = DarkBrown,
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = DarkBrown,
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = CreamBackground),
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(IndianRegion.entries, key = { it.name }) { region ->
                val selected = region == selectedRegion
                FilterChip(
                    selected = selected,
                    onClick = { selectedRegion = region },
                    label = { Text(region.displayName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = TerracottaOrange,
                        selectedLabelColor = WarmCardSurface,
                        containerColor = WarmCardSurface,
                        labelColor = DarkBrown,
                    ),
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkBrown),
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MutedGold.copy(alpha = 0.25f),
                        ) {
                            Text(
                                text = "${regionalCrafts.size} Traditional Crafts",
                                style = MaterialTheme.typography.labelMedium,
                                color = SoftGold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = selectedRegion.displayName,
                            style = MaterialTheme.typography.headlineLarge,
                            color = CreamBackground,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = selectedRegion.heritageTitle,
                            style = MaterialTheme.typography.titleMedium,
                            color = SoftGold,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = selectedRegion.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CreamBackground.copy(alpha = 0.88f),
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                        ) {
                            TextButton(onClick = { onExploreRegionInCatalog(selectedRegion) }) {
                                Text(
                                    text = "Filter in Explore",
                                    color = SoftGold,
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = SoftGold,
                                )
                            }
                        }
                    }
                }
            }

            items(regionalCrafts, key = { it.id }) { craft ->
                CraftListCard(
                    craft = craft,
                    isFavorite = craft.id in favoriteIds,
                    onClick = { onCraftClick(craft.id) },
                    onToggleFavorite = { onToggleFavorite(craft.id) },
                )
            }
        }
    }
}
