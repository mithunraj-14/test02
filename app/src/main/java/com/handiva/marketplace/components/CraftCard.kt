package com.handiva.marketplace.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.model.Handicraft
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.DeepGold
import com.handiva.marketplace.theme.EspressoInk
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@Composable
fun FavoriteIconButton(
    isFavorite: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = WarmCardSurface.copy(alpha = 0.92f),
) {
    val scale by animateFloatAsState(
        targetValue = if (isFavorite) 1.12f else 1.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "fav_scale",
    )
    val iconTint by animateColorAsState(
        targetValue = if (isFavorite) TerracottaOrange else DarkBrown,
        label = "fav_tint",
    )

    Surface(
        shape = CircleShape,
        color = containerColor,
        shadowElevation = 3.dp,
        modifier = modifier.size(36.dp),
    ) {
        IconButton(
            onClick = onToggle,
            modifier = Modifier.fillMaxSize(),
        ) {
            Icon(
                imageVector = if (isFavorite) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = if (isFavorite) "Remove from Collection" else "Save to Collection",
                tint = iconTint,
                modifier = Modifier
                    .size(20.dp)
                    .scale(scale),
            )
        }
    }
}

@Composable
fun FeaturedCraftCard(
    craft: Handicraft,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .width(280.dp)
            .height(226.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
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
                                Color.Black.copy(alpha = 0.08f),
                                Color.Black.copy(alpha = 0.25f),
                                EspressoInk.copy(alpha = 0.88f),
                            )
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = SoftGold.copy(alpha = 0.94f),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (craft.giTagged) {
                            Icon(
                                imageVector = Icons.Filled.Verified,
                                contentDescription = "GI Tagged",
                                tint = DeepGold,
                                modifier = Modifier.size(13.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(
                            text = craft.category.displayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = EspressoInk,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
                FavoriteIconButton(isFavorite = isFavorite, onToggle = onToggleFavorite)
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp),
            ) {
                Text(
                    text = craft.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = CreamBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = MutedGold,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${craft.originPlace}, ${craft.region.displayName}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CreamBackground.copy(alpha = 0.9f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = craft.tagline,
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftGold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun CraftListCard(
    craft: Handicraft,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
        border = BorderStroke(1.dp, SandstoneBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(172.dp),
            ) {
                CraftImage(
                    imageRes = craft.imageRes,
                    contentDescription = craft.name,
                    modifier = Modifier.fillMaxSize(),
                )
                FavoriteIconButton(
                    isFavorite = isFavorite,
                    onToggle = onToggleFavorite,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp),
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = EspressoInk.copy(alpha = 0.78f),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp),
                ) {
                    Text(
                        text = craft.region.displayName,
                        style = MaterialTheme.typography.labelMedium,
                        color = CreamBackground,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }

            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = SoftTerracotta,
                    ) {
                        Text(
                            text = craft.category.displayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = TerracottaOrange,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                    }
                    if (craft.giTagged) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Verified,
                                contentDescription = "GI Tagged",
                                tint = MutedGold,
                                modifier = Modifier.size(14.dp),
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "GI Heritage",
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepGold,
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = craft.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = DarkBrown,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = craft.tagline,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedUmber,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Origin: ${craft.originPlace}  •  Artisan: ${craft.artisanName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TerracottaOrange,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun CompactCraftTile(
    craft: Handicraft,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .width(172.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
        border = BorderStroke(1.dp, SandstoneBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(114.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
            ) {
                CraftImage(
                    imageRes = craft.imageRes,
                    contentDescription = craft.name,
                    modifier = Modifier.fillMaxSize(),
                )
                FavoriteIconButton(
                    isFavorite = isFavorite,
                    onToggle = onToggleFavorite,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                )
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = craft.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = DarkBrown,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = craft.region.displayName,
                    style = MaterialTheme.typography.bodySmall,
                    color = TerracottaOrange,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
