# Quies

Minimal, edge-to-edge music player UI — **100% Kotlin + Jetpack Compose**.

## Liquid Glass

Official [Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) (Backdrop) from Maven Central:

```kotlin
implementation("io.github.kyant0:backdrop-android:2.0.1")
```

APIs used:

- `rememberLayerBackdrop()`
- `Modifier.layerBackdrop(backdrop)`
- `Modifier.drawBackdrop(..., effects = { vibrancy(); blur(...); lens(...) })`

Lens / RuntimeShader is gated behind API 33+. Older devices get a blurred dark-glass fallback.

## Layout

- Full-screen slow-moving mesh gradient (deep blue / purple / turquoise)
- Transparent top bar: vector Q-logo + QUIES + equalizer icon
- Open middle area with subtle waveform
- Bottom floating Liquid Glass dock (`RoundedCornerShape(32.dp)`):
  - Title / artist
  - Seekbar + timestamps
  - Previous / Play-Pause / Next with liquid press animation

## Build (local)

```bash
# If gradle-wrapper.jar is missing:
gradle wrapper --gradle-version 8.11.1

chmod +x gradlew
./gradlew assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`
