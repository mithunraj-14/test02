package com.handiva.marketplace.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.CraftImage
import com.handiva.marketplace.components.EmptyStateView
import com.handiva.marketplace.components.FavoriteIconButton
import com.handiva.marketplace.model.Handicraft
import com.handiva.marketplace.model.IndianRegion
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.DeepGold
import com.handiva.marketplace.theme.EspressoInk
import com.handiva.marketplace.theme.HeritageSage
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftParchment
import com.handiva.marketplace.theme.SoftSage
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CraftDetailsScreen(
    craft: Handicraft?,
    isFavorite: Boolean,
    onCraftViewed: () -> Unit,
    onBackClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    onRegionClick: (IndianRegion) -> Unit,
    onArtisanStoriesClick: () -> Unit,
) {
    if (craft == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamBackground)
                .padding(18.dp),
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = DarkBrown,
                )
            }
            EmptyStateView(
                icon = Icons.Filled.HistoryEdu,
                title = "Handicraft not found",
                description = "This craft entry could not be loaded.",
                ctaLabel = "Go Back",
                onCtaClick = onBackClick,
            )
        }
        return
    }

    LaunchedEffect(craft.id) {
        onCraftViewed()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
    ) {
        LazyColumn(
            contentPadding = PaddingValues(bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Hero Image Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(310.dp),
                ) {
                    CraftImage(
                        imageRes = craft.imageRes,
                        contentDescription = craft.name,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        EspressoInk.copy(alpha = 0.48f),
                                        Color.Transparent,
                                        EspressoInk.copy(alpha = 0.85f),
                                    )
                                )
                            )
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = WarmCardSurface.copy(alpha = 0.92f),
                            shadowElevation = 3.dp,
                        ) {
                            IconButton(onClick = onBackClick) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                    tint = DarkBrown,
                                )
                            }
                        }
                        FavoriteIconButton(
                            isFavorite = isFavorite,
                            onToggle = onToggleFavorite,
                        )
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(18.dp),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = TerracottaOrange,
                            ) {
                                Text(
                                    text = craft.category.displayName,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = WarmCardSurface,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            if (craft.giTagged) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = SoftGold,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Verified,
                                            contentDescription = "GI Tag",
                                            tint = DeepGold,
                                            modifier = Modifier.size(13.dp),
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "GI Tagged",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = EspressoInk,
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = craft.name,
                            style = MaterialTheme.typography.headlineLarge,
                            color = CreamBackground,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = craft.tagline,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftGold,
                        )
                    }
                }
            }

            // Origin & Region clickable card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp)
                        .clickable { onRegionClick(craft.region) },
                    shape = RoundedCornerShape(16.dp),
                    color = SoftParchment,
                    border = BorderStroke(1.dp, SandstoneBorder),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = SoftTerracotta,
                            modifier = Modifier.size(40.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = TerracottaOrange,
                                modifier = Modifier.padding(9.dp),
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Origin & Heritage Region",
                                style = MaterialTheme.typography.labelMedium,
                                color = MutedUmber,
                            )
                            Text(
                                text = "${craft.originPlace}, ${craft.region.displayName}",
                                style = MaterialTheme.typography.titleMedium,
                                color = DarkBrown,
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "View regional crafts",
                            tint = TerracottaOrange,
                        )
                    }
                }
            }

            // Historical Background
            item {
                DetailSectionCard(
                    icon = Icons.Filled.HistoryEdu,
                    title = "Historical Background",
                    modifier = Modifier.padding(horizontal = 18.dp),
                ) {
                    Text(
                        text = craft.history,
                        style = MaterialTheme.typography.bodyLarge,
                        color = DarkBrown,
                    )
                }
            }

            // Materials Used
            item {
                DetailSectionCard(
                    icon = Icons.Filled.Build,
                    title = "Materials Used",
                    modifier = Modifier.padding(horizontal = 18.dp),
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        craft.materials.forEach { material ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = SoftGold.copy(alpha = 0.55f),
                                border = BorderStroke(1.dp, MutedGold.copy(alpha = 0.5f)),
                            ) {
                                Text(
                                    text = material,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DarkBrown,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Manufacturing Process
            item {
                DetailSectionCard(
                    icon = Icons.Filled.Public,
                    title = "Traditional Manufacturing Process",
                    modifier = Modifier.padding(horizontal = 18.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        craft.manufacturingProcess.forEachIndexed { index, step ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = TerracottaOrange,
                                    modifier = Modifier.size(24.dp),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${index + 1}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = WarmCardSurface,
                                            fontWeight = FontWeight.Bold,
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DarkBrown,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }

            // Cultural Importance
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftSage),
                    border = BorderStroke(1.dp, HeritageSage.copy(alpha = 0.35f)),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Cultural Importance",
                            style = MaterialTheme.typography.titleMedium,
                            color = DarkBrown,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = craft.culturalImportance,
                            style = MaterialTheme.typography.bodyLarge,
                            color = EspressoInk,
                        )
                    }
                }
            }

            // Artisan Information
            item {
                DetailSectionCard(
                    icon = Icons.Filled.Person,
                    title = "Artisan Community & Lineage",
                    modifier = Modifier.padding(horizontal = 18.dp),
                ) {
                    Text(
                        text = craft.artisanName,
                        style = MaterialTheme.typography.titleMedium,
                        color = TerracottaOrange,
                    )
                    Text(
                        text = craft.artisanVillage,
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedUmber,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = craft.artisanBio,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkBrown,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = onArtisanStoriesClick,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, TerracottaOrange),
                    ) {
                        Text(
                            text = "Explore Artisan Stories",
                            color = TerracottaOrange,
                        )
                    }
                }
            }

            // Image attribution
            item {
                Text(
                    text = "Image credit: ${craft.imageAttribution}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedUmber,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }
        }

        // Sticky Bottom Save Action Bar
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            color = WarmCardSurface,
            shadowElevation = 10.dp,
            border = BorderStroke(1.dp, SandstoneBorder),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = onToggleFavorite,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFavorite) DarkBrown else TerracottaOrange,
                        contentColor = WarmCardSurface,
                    ),
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isFavorite) "Saved in My Collection" else "Save to My Collection",
                        style = MaterialTheme.typography.titleSmall,
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailSectionCard(
    icon: ImageVector,
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
        border = BorderStroke(1.dp, SandstoneBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = TerracottaOrange,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = DarkBrown,
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}
