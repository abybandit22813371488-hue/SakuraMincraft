# Sakura Launcher 🌸

An Android launcher project with a Sakura-inspired pink interface.

## Status

This is the initial project scaffold and planning document. It is not yet a functional Minecraft Java launcher, and no APK has been built.

## Planned features

- Android launcher interface with optional cherry-blossom effects.
- Minecraft Java version and runtime management.
- Microsoft sign-in through a supported authentication flow.
- Local profiles, clearly distinguished from licensed online authentication.
- Configurable performance settings and compatible mod guidance.
- Local skin collection, PNG import/export, and 3D preview.

## Engine integration

The selected Minecraft Java engine is [Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android), but it has **not** been imported yet. The safe fork/import procedure, build command, licensing notes, and current blockers are documented in [`docs/UPSTREAM_IMPORT.md`](docs/UPSTREAM_IMPORT.md). See also [`docs/MINECRAFT_ENGINE_INTEGRATION.md`](docs/MINECRAFT_ENGINE_INTEGRATION.md).

## Roadmap

1. Establish and verify a reproducible Android build.
2. Implement the Sakura-themed launcher UI.
3. Select and integrate a maintained Minecraft Java launcher/runtime implementation after reviewing its license and compatibility.
4. Add account, version, settings, and skin workflows.
5. Test on real Android devices before publishing an APK.

## Initial test target

Redmi Note 11 Pro 5G with 8 GB RAM. Performance settings will remain configurable and must be validated on-device.

## License

License and upstream attribution will be added after the architecture and dependencies are selected.