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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.CraftListCard
import com.handiva.marketplace.components.EmptyStateView
import com.handiva.marketplace.components.HandivaSearchField
import com.handiva.marketplace.data.HandivaUiState
import com.handiva.marketplace.model.CraftCategory
import com.handiva.marketplace.model.IndianRegion
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@Composable
fun ExploreScreen(
    uiState: HandivaUiState,
    onQueryChange: (String) -> Unit,
    onCategorySelect: (CraftCategory?) -> Unit,
    onRegionSelect: (IndianRegion?) -> Unit,
    onClearFilters: () -> Unit,
    onCraftClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
) {
    val hasActiveFilters = uiState.searchQuery.isNotBlank() ||
        uiState.selectedCategory != null ||
        uiState.selectedRegion != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
        ) {
            Text(
                text = "Explore Handicrafts",
                style = MaterialTheme.typography.headlineLarge,
                color = DarkBrown,
            )
            Text(
                text = "Filter by craft tradition, Indian state, or keyword",
                style = MaterialTheme.typography.bodySmall,
                color = MutedUmber,
            )
            Spacer(modifier = Modifier.height(12.dp))
            HandivaSearchField(
                query = uiState.searchQuery,
                onQueryChange = onQueryChange,
            )
        }

        // Category Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FilterChip(
                    selected = uiState.selectedCategory == null,
                    onClick = { onCategorySelect(null) },
                    label = { Text("All Categories") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = TerracottaOrange,
                        selectedLabelColor = WarmCardSurface,
                        containerColor = WarmCardSurface,
                        labelColor = DarkBrown,
                    ),
                )
            }
            items(CraftCategory.entries, key = { it.name }) { category ->
                val selected = uiState.selectedCategory == category
                FilterChip(
                    selected = selected,
                    onClick = {
                        onCategorySelect(if (selected) null else category)
                    },
                    label = { Text(category.displayName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = TerracottaOrange,
                        selectedLabelColor = WarmCardSurface,
                        containerColor = WarmCardSurface,
                        labelColor = DarkBrown,
                    ),
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Region Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FilterChip(
                    selected = uiState.selectedRegion == null,
                    onClick = { onRegionSelect(null) },
                    label = { Text("All States") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = DarkBrown,
                        selectedLabelColor = CreamBackground,
                        containerColor = SoftGold.copy(alpha = 0.45f),
                        labelColor = DarkBrown,
                    ),
                )
            }
            items(IndianRegion.entries, key = { it.name }) { region ->
                val selected = uiState.selectedRegion == region
                FilterChip(
                    selected = selected,
                    onClick = {
                        onRegionSelect(if (selected) null else region)
                    },
                    label = { Text(region.displayName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = DarkBrown,
                        selectedLabelColor = CreamBackground,
                        containerColor = SoftGold.copy(alpha = 0.45f),
                        labelColor = DarkBrown,
                    ),
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Showing ${uiState.filteredCrafts.size} of ${uiState.allCrafts.size} handicrafts",
                style = MaterialTheme.typography.labelLarge,
                color = MutedUmber,
            )
            if (hasActiveFilters) {
                TextButton(onClick = onClearFilters) {
                    Text(
                        text = "Clear Filters",
                        color = TerracottaOrange,
                    )
                }
            }
        }

        if (uiState.filteredCrafts.isEmpty()) {
            EmptyStateView(
                icon = Icons.Filled.SearchOff,
                title = "No matching handicrafts found",
                description = "Try clearing one of your state or category filters, or search for another craft name like Pattachitra, Pashmina, or Pottery.",
                ctaLabel = "Reset All Filters",
                onCtaClick = onClearFilters,
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                items(uiState.filteredCrafts, key = { it.id }) { craft ->
                    CraftListCard(
                        craft = craft,
                        isFavorite = craft.id in uiState.favoriteIds,
                        onClick = { onCraftClick(craft.id) },
                        onToggleFavorite = { onToggleFavorite(craft.id) },
                    )
                }
            }
        }
    }
}
