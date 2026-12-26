package com.handiva.marketplace.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.handiva.marketplace.model.ArtisanStory
import com.handiva.marketplace.model.CraftCategory
import com.handiva.marketplace.model.Handicraft
import com.handiva.marketplace.model.IndianRegion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HandivaUiState(
    val allCrafts: List<Handicraft> = emptyList(),
    val filteredCrafts: List<Handicraft> = emptyList(),
    val featuredCrafts: List<Handicraft> = emptyList(),
    val popularCrafts: List<Handicraft> = emptyList(),
    val favoriteCrafts: List<Handicraft> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val recentlyExploredCrafts: List<Handicraft> = emptyList(),
    val artisanStories: List<ArtisanStory> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: CraftCategory? = null,
    val selectedRegion: IndianRegion? = null,
)

class HandivaViewModel(private val repository: HandivaRepository) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val selectedCategory = MutableStateFlow<CraftCategory?>(null)
    private val selectedRegion = MutableStateFlow<IndianRegion?>(null)

    private val allCrafts = repository.getAllCrafts()
    private val artisanStories = repository.getAllArtisanStories()

    val uiState: StateFlow<HandivaUiState> = combine(
        repository.observeFavoriteIds(),
        repository.observeRecentCraftIds(),
        searchQuery,
        selectedCategory,
        selectedRegion,
    ) { favoriteList, recentIds, query, category, region ->
        val favSet = favoriteList.toSet()
        val trimmed = query.trim().lowercase()

        val filtered = allCrafts.filter { craft ->
            val matchesCategory = category == null || craft.category == category
            val matchesRegion = region == null || craft.region == region
            val matchesQuery = trimmed.isEmpty() ||
                craft.name.lowercase().contains(trimmed) ||
                craft.region.displayName.lowercase().contains(trimmed) ||
                craft.originPlace.lowercase().contains(trimmed) ||
                craft.category.displayName.lowercase().contains(trimmed) ||
                craft.materials.any { it.lowercase().contains(trimmed) }
            matchesCategory && matchesRegion && matchesQuery
        }

        val favorites = favoriteList.mapNotNull { id -> allCrafts.find { it.id == id } }
        val recents = recentIds.mapNotNull { id -> allCrafts.find { it.id == id } }

        HandivaUiState(
            allCrafts = allCrafts,
            filteredCrafts = filtered,
            featuredCrafts = allCrafts.filter { it.isFeatured },
            popularCrafts = allCrafts.filter { it.isPopular },
            favoriteCrafts = favorites,
            favoriteIds = favSet,
            recentlyExploredCrafts = recents,
            artisanStories = artisanStories,
            searchQuery = query,
            selectedCategory = category,
            selectedRegion = region,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HandivaUiState(
            allCrafts = allCrafts,
            filteredCrafts = allCrafts,
            featuredCrafts = allCrafts.filter { it.isFeatured },
            popularCrafts = allCrafts.filter { it.isPopular },
            artisanStories = artisanStories,
        )
    )

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun selectCategory(category: CraftCategory?) {
        selectedCategory.value = category
    }

    fun selectRegion(region: IndianRegion?) {
        selectedRegion.value = region
    }

    fun applyExploreFilters(
        query: String? = null,
        category: CraftCategory? = null,
        region: IndianRegion? = null,
    ) {
        if (query != null) searchQuery.value = query
        selectedCategory.value = category
        selectedRegion.value = region
    }

    fun clearFilters() {
        searchQuery.value = ""
        selectedCategory.value = null
        selectedRegion.value = null
    }

    fun toggleFavorite(craftId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(craftId)
        }
    }

    fun addFavorite(craftId: String) {
        viewModelScope.launch {
            repository.addFavorite(craftId)
        }
    }

    fun removeFavorite(craftId: String) {
        viewModelScope.launch {
            repository.removeFavorite(craftId)
        }
    }

    fun markCraftExplored(craftId: String) {
        viewModelScope.launch {
            repository.markExplored(craftId)
        }
    }

    fun getCraftById(id: String): Handicraft? = repository.getCraftById(id)

    class Factory(private val repository: HandivaRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HandivaViewModel(repository) as T
        }
    }
}
