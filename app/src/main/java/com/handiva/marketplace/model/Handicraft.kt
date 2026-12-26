package com.handiva.marketplace.model

import androidx.annotation.DrawableRes

enum class CraftCategory(
    val displayName: String,
    val subtitle: String,
) {
    POTTERY("Pottery", "Terracotta, glazed ceramics & black clay"),
    WOOD_CARVING("Wood Carving", "Lacquerware, puppets & walnut relief"),
    HANDLOOM("Handloom", "Silk weaves, tie-dye & embroidery"),
    METAL_CRAFTS("Metal Crafts", "Lost-wax bronze, bidri & speculum mirrors"),
    PAINTINGS("Paintings", "Gold leaf, natural dyes & folk scrolls"),
    BAMBOO_CRAFTS("Bamboo Crafts", "Cane weaving, coir & reed baskets"),
    STONE_CARVING("Stone Carving", "Temple reliefs & granite sculpture"),
    JEWELLERY("Jewellery", "Filigree, enamel & gold-on-glass"),
}

enum class IndianRegion(
    val displayName: String,
    val heritageTitle: String,
    val summary: String,
) {
    TAMIL_NADU(
        "Tamil Nadu",
        "Temples, Silk & Bronze Legacy",
        "From Chola lost-wax bronzes and Kanchipuram temple silks to gold-foiled Tanjore panels and Toda needlecraft."
    ),
    RAJASTHAN(
        "Rajasthan",
        "Royal Enamels, Glaze & Puppetry",
        "Desert guilds famed for Jaipur's quartz blue pottery, Pratapgarh thewa goldwork, meenakari, and marionette storytelling."
    ),
    GUJARAT(
        "Gujarat",
        "Living Nomadic Textiles & Castor Paint",
        "Kutch and Saurashtra preserve centuries-old bandhani tie-dye resists and hand-painted castor-oil rogan art."
    ),
    KERALA(
        "Kerala",
        "Backwater Fibres & Sacred Metallurgy",
        "Lush coastal coconut coir weaving stands alongside the guarded family alloy secrets of Aranmula metal mirrors."
    ),
    KARNATAKA(
        "Karnataka",
        "Lacquer Toys, Inlay & Court Painting",
        "Channapatna's organic wood-turned toys, Bidar's silver-inlaid bidriware, and Mysuru's gesso-gold paintings."
    ),
    ODISHA(
        "Odisha",
        "Sacred Scrolls, Filigree & Sandstone",
        "Raghurajpur palm-and-cloth pattachitras, Cuttack's silver tarakasi, tribal dhokra, and Konark's stone reliefs."
    ),
    BIHAR(
        "Bihar",
        "Mithila Murals & Golden Sikki Grass",
        "Women-led Mithila wall traditions and golden marsh-grass basketry passed through generations along the Gandak plains."
    ),
    WEST_BENGAL(
        "West Bengal",
        "Terracotta Horses & Tribal Metal",
        "Bankura's iconic long-necked terracotta horses and Jungle Mahal's coiled beeswax dhokra sculptures."
    ),
    KASHMIR(
        "Kashmir",
        "Himalayan Pashm & Carved Walnut",
        "Mountain weavers spinning ultra-fine Changthangi pashmina alongside master carvers of aged Kashmiri walnut wood."
    ),
    ANDHRA_PRADESH(
        "Andhra Pradesh",
        "Hand-Drawn Mythological Textiles",
        "Srikalahasti's tamarind-twig kalamkari narratives painted using jaggery, iron mordants, and myrobalan dyes."
    ),
    PUNJAB(
        "Punjab",
        "Heirloom Floral Needlecraft",
        "Vibrant geometric silk-floss phulkari shawls stitched from the reverse side of handspun khaddar cotton."
    ),
    NORTHEAST_INDIA(
        "Northeast India",
        "Living Bamboo & Serpentine Black Clay",
        "Assamese bamboo jaapi hats and Manipur's hand-moulded Longpi black stone-clay pottery fired over open hearths."
    ),
}

data class Handicraft(
    val id: String,
    val name: String,
    val region: IndianRegion,
    val originPlace: String,
    val category: CraftCategory,
    @DrawableRes val imageRes: Int,
    val tagline: String,
    val history: String,
    val materials: List<String>,
    val manufacturingProcess: List<String>,
    val culturalImportance: String,
    val artisanName: String,
    val artisanVillage: String,
    val artisanBio: String,
    val isFeatured: Boolean = false,
    val isPopular: Boolean = false,
    val giTagged: Boolean = false,
    val imageAttribution: String = "Wikimedia Commons (CC / Public Domain)",
)

data class ArtisanStory(
    val id: String,
    val name: String,
    val location: String,
    val region: IndianRegion,
    val craftName: String,
    val craftId: String,
    val yearsExperience: Int,
    val lineage: String,
    @DrawableRes val imageRes: Int,
    val quote: String,
    val story: String,
    val techniques: List<String>,
    val imageAttribution: String = "Wikimedia Commons (CC / Public Domain)",
)
