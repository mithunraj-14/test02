# HANDIVA – Regional Handicraft Marketplace

**Discover, Learn, Explore, Preserve**

Handiva is a native Android application built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Navigation Compose**, **Room**, and **Coil** to celebrate and preserve India's regional handicrafts and artisan lineages.

## Features
- **30 Authentic Indian Handicrafts** across 8 traditional categories (*Pottery, Wood Carving, Handloom, Metal Crafts, Paintings, Bamboo Crafts, Stone Carving, Jewellery*) and 12 Indian regions.
- **Offline-First Heritage Archive** with local drawable photography and Wikimedia Commons attributions.
- **Search & Multi-Filter Discovery** by craft name, Indian state, category, and raw materials.
- **Rich Craft Details** covering historical background, materials used, step-by-step manufacturing process, cultural importance, and artisan information.
- **Regional Heritage Atlas & Artisan Stories** highlighting state-wise traditions and master craftspeople.
- **My Collection & Recently Explored** persisted locally via **Room Database**.

## Tech Stack
- Kotlin 2.0.21 & Jetpack Compose (Material 3)
- Navigation Compose
- Room Database (KSP)
- Coil Compose
- Android SDK 35 (`minSdk = 24`, `targetSdk = 35`)

## Building
```bash
./gradlew assembleDebug
```
The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.
