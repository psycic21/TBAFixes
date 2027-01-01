# TBA Pack Fixes (`tbafixes`)

A small NeoForge **26.1.2** (`26.1.2.130`) fix mod for the TBA modpack.

## What It Fixes
- **Thaumaturge / Distant Horizons**: Guards Thaumaturge mana pod tinting (`PlantBlockColors$ManaPodTint`) against Distant Horizons' `TintWithoutLevelOverrider`.
- **Thaumaturgic Exploration / Jade**: Splits the Jade plugin (`TXJadePlugin`) into separate server and client providers for Soul Brazier tooltips.
- **Omni Pots / Botania**: Adds a valid static Botania soils hook (`OmniPotsSoils.isBotaniaSoil`) into `com.kirarra.omnipots.ExampleMod`.
- **Silent Gear Metalworks (`sgearmetalworks`)**: Provides fallback item models for 21 missing molten gem bucket items (`assets/sgearmetalworks/items/molten_*_bucket.json`).

All mixins are `@Pseudo` with `require = 0` and all target mod dependencies are optional.

## Requirements
- **Java 25** (Mojang ships Java 25 for Minecraft 26.1.2)
- **Minecraft 26.1.2** / **NeoForge `26.1.2.130`**

## Building
```powershell
# On Windows (ensure JAVA_HOME points to JDK 25)
.\gradlew.bat build
```
```bash
# On Linux / macOS
./gradlew build
```

The built mod JAR is output to `build/libs/tbafixes-1.0.0.jar`.

## Third-Party Mod Stubs
Compile-only stubs for optional third-party mod APIs (`snownee.jade`, `com.thaumaturgicexploration`, `velrondevs.botania`) live under `src/stubs/java/`. They are used only at compile time via `compileOnly sourceSets.stubs.output` and are **not** bundled into the output JAR.
