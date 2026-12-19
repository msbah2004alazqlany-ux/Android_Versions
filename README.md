# Android Versions (Assignment 2)

A Java Android app that lists twelve Android releases (Donut to Oreo) in a vertical `RecyclerView`.

## Features
- `RecyclerView` with a `LinearLayoutManager`
- `CardView` items using a `ConstraintLayout`, showing a logo, code name and version number
- `AndroidVersion` model class and a custom adapter
- Local vector logo in the drawable folder
- Tapping an item shows a Toast, e.g. "You selected: Lollipop (5.0 – 5.1.1)"
- Alternating row colors (light and dark palettes)
- Sort A–Z button that toggles back to the original order

## Run
1. Open the `AndroidVersions` folder in Android Studio and let Gradle sync.
2. Run the `app` configuration on an emulator or device (API 23+).
