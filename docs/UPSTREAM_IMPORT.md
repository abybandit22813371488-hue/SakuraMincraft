# Importing the Amethyst Android engine

This document records the safe migration path from the current Sakura Compose prototype to a real Minecraft Java launcher.

## Why this is a separate migration

The current repository is a small standalone Android/Compose app. Amethyst is a complete launcher with native components, runtime assets, Gradle modules, and Git submodules. It is not a normal Maven/Gradle dependency and must not be copied into the app module as a library.

Upstream's documented source build uses a recursive clone and the task `:app_pojavlauncher:assembleDebug`. The output is under `app_pojavlauncher/build/outputs/apk/debug/`. See the upstream [README](https://github.com/AngelAuraMC/Amethyst-Android/blob/v3_openjdk/README.md).

## Safe migration procedure

1. Keep this repository as the Sakura project record until the engine import is complete.
2. On GitHub, create a fork of `AngelAuraMC/Amethyst-Android` from branch `v3_openjdk` under the Sakura project owner's account. Preserve the upstream history; do not download a ZIP and re-upload it.
3. Clone the fork with submodules:
   ```bash
   git clone --recursive https://github.com/OWNER/Amethyst-Android.git SakuraLauncher
   cd SakuraLauncher
   git checkout -b sakura-branding
   ```
4. Confirm the untouched upstream project builds first:
   ```bash
   ./gradlew :app_pojavlauncher:assembleDebug
   ```
5. Only after a clean baseline build, apply Sakura changes in small commits: application label/package where safe, launcher icon, colors, fonts, artwork, and settings presentation. Avoid replacing engine, authentication, runtime, or native code just to change branding.
6. Rebuild after each group of changes and test on a physical Android device. Keep a record of the exact upstream commit used.
7. Bring the Sakura prototype's useful design work into the fork; do not try to merge the prototype's root Gradle configuration over Amethyst's build system.

## Licensing and distribution

Amethyst is licensed under GNU LGPL v3. Retain its license and copyright notices, include required license texts with distributed builds, and provide corresponding source and modifications as required by the license. Review all bundled dependency licenses separately; the upstream README lists components with different licenses and some unresolved license notes.

## Current status (2026-12-20)

- Sakura repository: initial Compose prototype and project documentation.
- Amethyst engine: selected as the technical base, but not imported into this repository.
- No Sakura APK has been built or device-tested.
- The connected GitHub file tools can edit repository files, but do not provide a complete recursive Git clone/push workflow with submodules. The actual engine import therefore requires a Git-capable environment or GitHub's fork workflow; pretending a file-by-file API copy is equivalent would produce an incomplete and likely unbuildable project.

## First acceptance checks

- [ ] Recursive clone includes all required submodules.
- [ ] Unmodified upstream debug build succeeds.
- [ ] APK installs and opens on the Redmi Note 11 Pro 5G.
- [ ] Vanilla Minecraft Java profile can be configured and launched.
- [ ] Microsoft authentication is tested through the supported flow.
- [ ] Sakura branding is applied without breaking engine behavior.
- [ ] LGPL and dependency notices/source obligations are met.
