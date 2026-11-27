# Quies

Minimal, edge-to-edge music player UI built with **100% Kotlin + Jetpack Compose**.

## Liquid Glass

Uses the official [Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) (Backdrop) library from Maven Central:

```kotlin
implementation("io.github.kyant0:backdrop-android:2.0.1")
```

Real APIs only:

- `rememberLayerBackdrop()`
- `Modifier.layerBackdrop(backdrop)`
- `Modifier.drawBackdrop(..., effects = { vibrancy(); blur(...); lens(...) })`

Lens / RuntimeShader refraction is gated behind `Build.VERSION.SDK_INT >= 33`. Older devices receive a safe blurred dark-glass fallback so `./gradlew assembleDebug` always succeeds.

## Layout

- Full-screen slow-moving mesh gradient background (deep blue / purple / turquoise)
- Transparent top bar with vector Q-logo (`ic_quies_logo`) + “QUIES” + equalizer icon
- Open middle area with a subtle animated waveform
- Single bottom floating Liquid Glass dock (`RoundedCornerShape(32.dp)`) containing:
  - Title / artist
  - Seekbar + timestamps
  - Previous / Play-Pause / Next with liquid press scale animation

## Build

```bash
chmod +x gradlew
./gradlew assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

## CI

`.github/workflows/build-apk.yml` runs on push, sets up JDK 17 + Gradle cache, builds the debug APK and uploads it as an artifact.
