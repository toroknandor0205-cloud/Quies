# Quies

Edge-to-edge music player UI in **Kotlin + Jetpack Compose**, with true Liquid Glass from [Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) **1.0.6** (Android-native Jetpack Compose API).

## Dependency

```kotlin
implementation("io.github.kyant0:backdrop:1.0.6")
implementation("io.github.kyant0:shapes:1.2.0")
```

Real APIs only:

- `rememberLayerBackdrop()`
- `Modifier.layerBackdrop(backdrop)`
- `Modifier.drawBackdrop(..., effects = { vibrancy(); blur(...); lens(...) })`

`lens` requires API 33+; below that a dark blurred glass fallback is used.

## UI

- Full-screen animated mesh gradient background
- Top bar: Q logo + QUIES + equalizer
- Center: subtle waveform
- Bottom floating Liquid Glass dock (32.dp corners): title, seekbar, transport with press scale

## Local build

```bash
gradle wrapper --gradle-version 8.11.1   # once, creates gradle-wrapper.jar
./gradlew assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

Open the project in Android Studio (Ladybug+) and Run on a device/emulator.
