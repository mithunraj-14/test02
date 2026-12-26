package com.handiva.marketplace.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.components.HandivaEmblem
import com.handiva.marketplace.model.ArtisanStory
import com.handiva.marketplace.model.Handicraft
import com.handiva.marketplace.theme.CreamBackground
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.MutedGold
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SandstoneBorder
import com.handiva.marketplace.theme.SoftGold
import com.handiva.marketplace.theme.SoftParchment
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    allCrafts: List<Handicraft>,
    artisanStories: List<ArtisanStory>,
    onBackClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "About Handiva",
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
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkBrown),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        HandivaEmblem(
                            size = 74.dp,
                            ringColor = MutedGold,
                            petalColor = TerracottaOrange,
                            vesselColor = CreamBackground,
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "HANDIVA",
                            style = MaterialTheme.typography.headlineLarge,
                            color = CreamBackground,
                        )
                        Text(
                            text = "Discover, Learn, Explore, Preserve",
                            style = MaterialTheme.typography.titleSmall,
                            color = SoftGold,
                        )
                    }
                }
            }

            item {
                AboutInfoCard(
                    title = "Our Purpose",
                    body = "Handiva is an educational regional handicraft marketplace built to help students, travelers, designers, and cultural enthusiasts explore India's extraordinary handmade traditions. Each entry documents historical roots, natural raw materials, step-by-step craft processes, cultural significance, and the artisan communities who keep these skills alive.",
                )
            }

            item {
                AboutInfoCard(
                    title = "Why Preserving Traditional Crafts Matters",
                    body = "India's handicraft ecosystems sustain millions of rural and semi-urban families while embodying centuries of low-carbon, locally sourced ecology—from wild silk cocoons and natural vegetable mordants to river clay and hand-carved timber. Documenting, recognizing Geographical Indication (GI) heritage, and celebrating master artisans empowers informed appreciation and ethical patronage.",
                )
            }

            item {
                AboutInfoCard(
                    title = "Inside This Offline Archive",
                    body = "• ${allCrafts.size} curated Indian handicrafts across 8 traditional disciplines\n• 12 regional heritage profiles spanning north, south, east, west, and northeast India\n• ${artisanStories.size} in-depth artisan narratives and technique guides\n• Offline Room database persistence for your personal saved collection and exploration history",
                )
            }

            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SoftParchment,
                    border = BorderStroke(1.dp, SandstoneBorder),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Photography & Open-License Attributions",
                            style = MaterialTheme.typography.titleMedium,
                            color = DarkBrown,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "All handicraft and artisan photographs bundled in Handiva are sourced from Wikimedia Commons under Creative Commons or Public Domain licenses:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedUmber,
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        allCrafts.forEachIndexed { idx, craft ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = craft.name,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DarkBrown,
                                    modifier = Modifier.weight(0.42f),
                                )
                                Text(
                                    text = craft.imageAttribution,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedUmber,
                                    modifier = Modifier.weight(0.58f),
                                )
                            }
                            if (idx < allCrafts.lastIndex) {
                                HorizontalDivider(color = SandstoneBorder.copy(alpha = 0.6f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AboutInfoCard(title: String, body: String) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCardSurface),
        border = BorderStroke(1.dp, SandstoneBorder),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = TerracottaOrange,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge,
                color = DarkBrown,
            )
        }
    }
}
