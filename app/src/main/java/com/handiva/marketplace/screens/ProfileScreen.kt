package com.handiva.marketplace.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.HandivaEmblem
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@Composable
fun ProfileScreen(
    savedCount: Int,
    exploredCount: Int,
    totalCraftsCount: Int,
    onRegionalHeritageClick: () -> Unit,
    onArtisanStoriesClick: () -> Unit,
    onCollectionClick: () -> Unit,
    onExploreClick: () -> Unit,
    onAboutClick: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text(
                text = "Heritage Hub",
                style = MaterialTheme.typography.headlineLarge,
                color = DarkBrown,
            )
            Text(
                text = "Your learning progress, regional atlas & artisan stories",
                style = MaterialTheme.typography.bodySmall,
                color = MutedUmber,
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = DarkBrown),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        HandivaEmblem(
                            size = 54.dp,
                            ringColor = MutedGold,
                            petalColor = TerracottaOrange,
                            vesselColor = CreamBackground,
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = "Craft Preservationist",
                                style = MaterialTheme.typography.titleLarge,
                                color = CreamBackground,
                            )
                            Text(
                                text = "Discover, Learn, Explore, Preserve",
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftGold,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        StatBadge(value = savedCount.toString(), label = "Saved")
                        StatBadge(value = exploredCount.toString(), label = "Explored")
                        StatBadge(value = totalCraftsCount.toString(), label = "Catalog")
                    }
                }
            }
        }

        item {
            Text(
                text = "Explore Heritage",
                style = MaterialTheme.typography.titleMedium,
                color = DarkBrown,
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ProfileMenuRow(
                    icon = Icons.Filled.Map,
                    title = "Regional Heritage Atlas",
                    subtitle = "Browse crafts across 12 Indian states & regions",
                    onClick = onRegionalHeritageClick,
                )
                ProfileMenuRow(
                    icon = Icons.Filled.Groups,
                    title = "Artisan Stories",
                    subtitle = "Profiles, workshops & ancestral techniques",
                    onClick = onArtisanStoriesClick,
                )
                ProfileMenuRow(
                    icon = Icons.Filled.Bookmark,
                    title = "My Saved Collection",
                    subtitle = "$savedCount favorite handicrafts saved locally",
                    onClick = onCollectionClick,
                )
                ProfileMenuRow(
                    icon = Icons.Filled.Explore,
                    title = "Browse All Categories",
                    subtitle = "Pottery, Wood, Handloom, Metal, Painting & more",
                    onClick = onExploreClick,
                )
                ProfileMenuRow(
                    icon = Icons.Filled.Info,
                    title = "About Handiva & Image Credits",
                    subtitle = "Project mission, preservation ethos & attributions",
                    onClick = onAboutClick,
                )
            }
        }
    }
}

@Composable
private fun StatBadge(value: String, label: String) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = CreamBackground.copy(alpha = 0.12f),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = SoftGold,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = CreamBackground.copy(alpha = 0.85f),
            )
        }
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = WarmCardSurface,
        border = BorderStroke(1.dp, SandstoneBorder),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = CircleShape,
                color = SoftTerracotta,
                modifier = Modifier.size(42.dp),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = TerracottaOrange,
                    modifier = Modifier.padding(10.dp),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = DarkBrown,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedUmber,
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MutedUmber,
            )
        }
    }
}
