# Digital Passport — Android App (Free Tier MVP)

An offline-first, tactile digital passport application for Android. Users collect realistic, procedurally rendered travel stamps with zero ongoing server or external API costs in the Free Tier.

---

## 1. Core Philosophy & Constraints (Free Tier MVP)
- **Zero Server / API Overhead:** All GPS resolution, geocoding, storage, and stamp rendering happen 100% locally on the user's device.
- **Tactile & Nostalgic UI:** Mimics a physical passport—textured leather cover, 3D cover-opening animation, aged parchment pages, and realistic ink stamps that tilt, overlap, and age over time.
- **No Vibe Coding:** Keep layers strictly separated (UI, ViewModel, Domain/Location, Data/Room). Every UI screen must be responsive and edge-to-edge.

---

## 2. Tech Stack & Architecture
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose + Material 3
- **Architecture:** MVVM (Single-Activity Compose, `ViewModel` + `StateFlow`)
- **Local Database:** Android Room (SQLite)
- **Location & Geocoding:** `FusedLocationProviderClient` + Android built-in `Geocoder` (on-device, zero API billing)
- **Graphics & Effects:** Jetpack Compose `Canvas`, `graphicsLayer`, `BlendMode`, and `ShaderBrush`

### Folder Structure
```text
app/src/main/java/com/yourapp/passport/
├── data/
│   ├── local/          # Room Database, StampDao, TypeConverters
│   └── repository/     # StampRepository (single source of truth)
├── domain/
│   └── model/          # PassportStamp, TransitMode, InkColor, CoverState
├── location/           # FreeLocationHelper (GPS + offline fallback + Geocoder)
├── ui/
│   ├── components/     # ProceduralStamp, PassportSurface (leather & paper), FlipCard
│   ├── screens/        # CoverScreen, PassportBookScreen, StampCreatorSheet
│   ├── theme/          # Color palettes (parchment, navy leather, gold foil), Typography
│   └── PassportViewModel.kt
└── MainActivity.kt     # Edge-to-edge setup & navigation host
