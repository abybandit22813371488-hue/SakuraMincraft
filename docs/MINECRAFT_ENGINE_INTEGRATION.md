# Minecraft engine integration plan

## Architecture decision

Sakura Launcher will use the maintained Android implementation in [AngelAuraMC/Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android) as its Minecraft Java runtime/launcher base, rather than trying to reimplement Minecraft launching in a small standalone Compose app.

Upstream repository facts checked on 2026-12-20:
- Default branch: `v3_openjdk`
- Android module build task: `:app_pojavlauncher:assembleDebug`
- Upstream license: GNU LGPL-3.0
- Upstream project supports Minecraft Java and Fabric/Forge modding.

## Important implementation constraints

1. Keep upstream license notices and provide the corresponding LGPL source/changes when distributing binaries.
2. Keep Sakura branding and UI changes in clearly documented patches or a maintained fork.
3. Do not copy upstream source into this repository until its submodules, build scripts, native libraries, and license obligations are handled correctly.
4. Microsoft authentication must use the supported official flow; never collect or store a user's Microsoft password directly.
5. Local/offline profiles must be labelled as offline and must not be presented as licensed Microsoft accounts.
6. Only offer mods and optimizations compatible with the selected Minecraft version and mod loader.

## Device target and initial defaults

Target device for first tests: Redmi Note 11 Pro 5G, 8 GB RAM.
Suggested starting settings for testing (not guaranteed performance): 3 GB Java heap, 6 render-distance chunks, 4 simulation-distance chunks, 60 FPS cap. Make each setting adjustable and validate on-device.

## Next engineering steps

- Create a dedicated Sakura fork/branch from the upstream `v3_openjdk` branch, preserving all upstream history and submodules.
- Apply Sakura package name, app label, icon, theme, and launcher assets in the upstream Android app module.
- Build with the upstream documented task: `./gradlew :app_pojavlauncher:assembleDebug`.
- Test installation, Microsoft sign-in, offline profile labelling, Java runtime provisioning, and launching a vanilla version before adding optional mod features.

## Current repository status

The small Compose app in this repository is only a visual prototype. It is not yet connected to the Minecraft engine. The upstream integration has not yet been performed, and no Sakura APK has been built or tested.
