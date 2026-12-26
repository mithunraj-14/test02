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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.CraftImage
import com.handiva.marketplace.components.EmptyStateView
import com.handiva.marketplace.model.Handicraft
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface
import kotlinx.coroutines.launch

@Composable
fun CollectionScreen(
    favoriteCrafts: List<Handicraft>,
    onCraftClick: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit,
    onUndoRemove: (String) -> Unit,
    onExploreClick: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        containerColor = CreamBackground,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(CreamBackground),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "My Collection",
                        style = MaterialTheme.typography.headlineLarge,
                        color = DarkBrown,
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = SoftTerracotta,
                    ) {
                        Text(
                            text = "${favoriteCrafts.size} Saved",
                            style = MaterialTheme.typography.labelLarge,
                            color = TerracottaOrange,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Stored offline in your personal heritage archive",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedUmber,
                )
            }

            if (favoriteCrafts.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    EmptyStateView(
                        icon = Icons.Filled.BookmarkBorder,
                        title = "Your craft collection is empty",
                        description = "Save traditional handicrafts as you explore India's living heritage to revisit their materials, process, and artisan stories offline.",
                        ctaLabel = "Discover Handicrafts",
                        onCtaClick = onExploreClick,
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(favoriteCrafts, key = { it.id }) { craft ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onCraftClick(craft.id) },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
                            border = BorderStroke(1.dp, SandstoneBorder),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                CraftImage(
                                    imageRes = craft.imageRes,
                                    contentDescription = craft.name,
                                    modifier = Modifier
                                        .size(88.dp)
                                        .clip(RoundedCornerShape(14.dp)),
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = craft.category.displayName,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = TerracottaOrange,
                                    )
                                    Text(
                                        text = craft.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = DarkBrown,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = "${craft.originPlace}, ${craft.region.displayName}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MutedUmber,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = craft.tagline,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = DarkBrown.copy(alpha = 0.78f),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        onRemoveFavorite(craft.id)
                                        scope.launch {
                                            val result = snackbarHostState.showSnackbar(
                                                message = "Removed ${craft.name} from collection",
                                                actionLabel = "Undo",
                                                duration = SnackbarDuration.Short,
                                            )
                                            if (result == SnackbarResult.ActionPerformed) {
                                                onUndoRemove(craft.id)
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.DeleteOutline,
                                        contentDescription = "Remove ${craft.name}",
                                        tint = TerracottaOrange,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
