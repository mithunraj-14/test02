package com.handiva.marketplace.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.CraftImage
import com.handiva.marketplace.model.ArtisanStory
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.EspressoInk
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftParchment
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ArtisanStoriesScreen(
    stories: List<ArtisanStory>,
    onBackClick: () -> Unit,
    onCraftClick: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Artisan Stories",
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

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SoftParchment,
                    border = BorderStroke(1.dp, SandstoneBorder),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Hands That Preserve Heritage",
                            style = MaterialTheme.typography.headlineMedium,
                            color = DarkBrown,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Behind every clay vessel, silk warp, and painted scroll stands a family lineage safeguarding centuries of ecological and cultural wisdom.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedUmber,
                        )
                    }
                }
            }

            items(stories, key = { it.id }) { story ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
                    border = BorderStroke(1.dp, SandstoneBorder),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp),
                        ) {
                            CraftImage(
                                imageRes = story.imageRes,
                                contentDescription = story.name,
                                modifier = Modifier.fillMaxSize(),
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                EspressoInk.copy(alpha = 0.85f),
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp),
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = SoftGold,
                                ) {
                                    Text(
                                        text = "${story.yearsExperience}+ yrs • ${story.lineage}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = EspressoInk,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = story.name,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = CreamBackground,
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.LocationOn,
                                        contentDescription = null,
                                        tint = MutedGold,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${story.location}, ${story.region.displayName}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CreamBackground.copy(alpha = 0.9f),
                                    )
                                }
                            }
                        }

                        Column(modifier = Modifier.padding(16.dp)) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = SoftTerracotta.copy(alpha = 0.55f),
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.Top,
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.FormatQuote,
                                        contentDescription = null,
                                        tint = TerracottaOrange,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = story.quote,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontStyle = FontStyle.Italic,
                                        ),
                                        color = DarkBrown,
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = story.story,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkBrown,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Traditional Techniques",
                                style = MaterialTheme.typography.labelLarge,
                                color = TerracottaOrange,
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                story.techniques.forEach { tech ->
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = SoftParchment,
                                        border = BorderStroke(1.dp, SandstoneBorder),
                                    ) {
                                        Text(
                                            text = tech,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = DarkBrown,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Photo credit: ${story.imageAttribution}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedUmber,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { onCraftClick(story.craftId) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = TerracottaOrange,
                                    contentColor = WarmCardSurface,
                                ),
                            ) {
                                Text("Explore ${story.craftName}")
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
