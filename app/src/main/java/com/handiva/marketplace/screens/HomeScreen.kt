package com.handiva.marketplace.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Hardware
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.CompactCraftTile
import com.handiva.marketplace.components.FeaturedCraftCard
import com.handiva.marketplace.components.HandivaBrandHeader
import com.handiva.marketplace.components.SectionHeader
import com.handiva.marketplace.data.HandivaUiState
import com.handiva.marketplace.model.CraftCategory
import com.handiva.marketplace.model.IndianRegion
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.DeepTerracotta
import com.handiva.marketplace.theme.EspressoInk
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftParchment
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@Composable
fun HomeScreen(
    uiState: HandivaUiState,
    onSearchSubmit: (String) -> Unit,
    onCategoryClick: (CraftCategory) -> Unit,
    onRegionClick: (IndianRegion) -> Unit,
    onCraftClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onExploreAllClick: () -> Unit,
    onArtisanStoriesClick: () -> Unit,
    onAboutClick: () -> Unit,
) {
    val recentOrSuggested = if (uiState.recentlyExploredCrafts.isNotEmpty()) {
        uiState.recentlyExploredCrafts
    } else {
        uiState.allCrafts.take(5)
    }
    val recentTitle = if (uiState.recentlyExploredCrafts.isNotEmpty()) {
        "Recently Explored"
    } else {
        "Start Your Journey"
    }
    val recentSubtitle = if (uiState.recentlyExploredCrafts.isNotEmpty()) {
        "Pick up where you left off"
    } else {
        "Curated heritage icons to inspect first"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp),
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    HandivaBrandHeader()
                    Surface(
                        shape = CircleShape,
                        color = SoftParchment,
                    ) {
                        IconButton(onClick = onAboutClick) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = "About Handiva",
                                tint = DarkBrown,
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Welcome Heritage Card
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkBrown),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(EspressoInk, DarkBrown, DeepTerracotta)
                                )
                            )
                            .padding(20.dp),
                    ) {
                        Column {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MutedGold.copy(alpha = 0.22f),
                            ) {
                                Text(
                                    text = "LIVING HERITAGE OF INDIA",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SoftGold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Namaste, Craft Explorer",
                                style = MaterialTheme.typography.headlineLarge,
                                color = CreamBackground,
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Uncover ${uiState.allCrafts.size} timeless crafts, natural materials, and artisan lineages across ${IndianRegion.entries.size} Indian regions.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CreamBackground.copy(alpha = 0.88f),
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Functional Search Trigger Bar
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSearchSubmit("") },
                    shape = RoundedCornerShape(16.dp),
                    color = WarmCardSurface,
                    border = BorderStroke(1.dp, SandstoneBorder),
                    shadowElevation = 2.dp,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search handicrafts",
                            tint = TerracottaOrange,
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Search Tanjore, Pashmina, Rajasthan...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedUmber,
                            modifier = Modifier.weight(1f),
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SoftTerracotta,
                        ) {
                            Text(
                                text = "Explore",
                                style = MaterialTheme.typography.labelMedium,
                                color = TerracottaOrange,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            )
                        }
                    }
                }
            }
        }

        // Featured Handicrafts
        item {
            Column {
                SectionHeader(
                    title = "Featured Handicrafts",
                    subtitle = "Signature masterpieces of Indian craftsmanship",
                    actionLabel = "See All",
                    onActionClick = onExploreAllClick,
                    modifier = Modifier.padding(horizontal = 18.dp),
                )
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(uiState.featuredCrafts, key = { it.id }) { craft ->
                        FeaturedCraftCard(
                            craft = craft,
                            isFavorite = craft.id in uiState.favoriteIds,
                            onClick = { onCraftClick(craft.id) },
                            onToggleFavorite = { onToggleFavorite(craft.id) },
                        )
                    }
                }
            }
        }

        // Popular Categories (All 8 categories)
        item {
            Column(modifier = Modifier.padding(horizontal = 18.dp)) {
                SectionHeader(
                    title = "Craft Categories",
                    subtitle = "8 classical Indian material traditions",
                )
                Spacer(modifier = Modifier.height(12.dp))
                val categories = CraftCategory.entries
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    categories.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            pair.forEach { category ->
                                val count = uiState.allCrafts.count { it.category == category }
                                CategoryTile(
                                    category = category,
                                    craftCount = count,
                                    onClick = { onCategoryClick(category) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Regional Collections
        item {
            Column {
                SectionHeader(
                    title = "Regional Collections",
                    subtitle = "Explore craft heritage state by state",
                    actionLabel = "All States",
                    onActionClick = { onRegionClick(IndianRegion.TAMIL_NADU) },
                    modifier = Modifier.padding(horizontal = 18.dp),
                )
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(IndianRegion.entries, key = { it.name }) { region ->
                        val count = uiState.allCrafts.count { it.region == region }
                        RegionCollectionCard(
                            region = region,
                            craftCount = count,
                            onClick = { onRegionClick(region) },
                        )
                    }
                }
            }
        }

        // Popular Crafts
        item {
            Column {
                SectionHeader(
                    title = "Popular Crafts",
                    subtitle = "Most loved across Handiva",
                    actionLabel = "Explore",
                    onActionClick = onExploreAllClick,
                    modifier = Modifier.padding(horizontal = 18.dp),
                )
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(uiState.popularCrafts, key = { it.id }) { craft ->
                        CompactCraftTile(
                            craft = craft,
                            isFavorite = craft.id in uiState.favoriteIds,
                            onClick = { onCraftClick(craft.id) },
                            onToggleFavorite = { onToggleFavorite(craft.id) },
                        )
                    }
                }
            }
        }

        // Recently Explored Crafts
        item {
            Column {
                SectionHeader(
                    title = recentTitle,
                    subtitle = recentSubtitle,
                    modifier = Modifier.padding(horizontal = 18.dp),
                )
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(recentOrSuggested, key = { "recent_${it.id}" }) { craft ->
                        CompactCraftTile(
                            craft = craft,
                            isFavorite = craft.id in uiState.favoriteIds,
                            onClick = { onCraftClick(craft.id) },
                            onToggleFavorite = { onToggleFavorite(craft.id) },
                        )
                    }
                }
            }
        }

        // Artisan Stories Spotlight
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .clickable { onArtisanStoriesClick() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SoftParchment),
                border = BorderStroke(1.dp, SandstoneBorder),
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = TerracottaOrange,
                        modifier = Modifier.size(52.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.WorkspacePremium,
                            contentDescription = null,
                            tint = CreamBackground,
                            modifier = Modifier.padding(12.dp),
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Meet India's Master Artisans",
                            style = MaterialTheme.typography.titleMedium,
                            color = DarkBrown,
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "Read ${uiState.artisanStories.size} stories of lineage, natural dyes, and ancestral techniques.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedUmber,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open Artisan Stories",
                        tint = TerracottaOrange,
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryTile(
    category: CraftCategory,
    craftCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = WarmCardSurface,
        border = BorderStroke(1.dp, SandstoneBorder),
        shadowElevation = 1.dp,
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SoftTerracotta,
                modifier = Modifier.size(40.dp),
            ) {
                Icon(
                    imageVector = categoryIcon(category),
                    contentDescription = null,
                    tint = TerracottaOrange,
                    modifier = Modifier.padding(9.dp),
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = category.displayName,
                    style = MaterialTheme.typography.titleSmall,
                    color = DarkBrown,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "$craftCount crafts",
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedUmber,
                )
            }
        }
    }
}

@Composable
private fun RegionCollectionCard(
    region: IndianRegion,
    craftCount: Int,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .width(205.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
        border = BorderStroke(1.dp, SandstoneBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = SoftGold,
                ) {
                    Text(
                        text = "$craftCount Traditions",
                        style = MaterialTheme.typography.labelMedium,
                        color = DarkBrown,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = TerracottaOrange,
                    modifier = Modifier.size(16.dp),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = region.displayName,
                style = MaterialTheme.typography.titleLarge,
                color = DarkBrown,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = region.heritageTitle,
                style = MaterialTheme.typography.bodySmall,
                color = TerracottaOrange,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = region.summary,
                style = MaterialTheme.typography.bodySmall,
                color = MutedUmber,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

fun categoryIcon(category: CraftCategory): ImageVector = when (category) {
    CraftCategory.POTTERY -> Icons.Filled.Category
    CraftCategory.WOOD_CARVING -> Icons.Filled.Forest
    CraftCategory.HANDLOOM -> Icons.Filled.Checkroom
    CraftCategory.METAL_CRAFTS -> Icons.Filled.Hardware
    CraftCategory.PAINTINGS -> Icons.Filled.Brush
    CraftCategory.BAMBOO_CRAFTS -> Icons.Filled.Spa
    CraftCategory.STONE_CARVING -> Icons.Filled.AccountBalance
    CraftCategory.JEWELLERY -> Icons.Filled.Diamond
}
