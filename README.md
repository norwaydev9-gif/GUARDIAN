# GUARDIAN

GUARDIAN is an Android-to-Android remote assistance project targeting support sessions over the public Internet.

## Current repository state

- [x] Native Android/Kotlin project scaffold
- [x] GitHub Actions debug APK build workflow
- [x] Portuguese-first starter screen
- [x] Detailed implementation handoff for AntiGem
- [ ] Genuine RustDesk Android engine integration
- [ ] Authenticated pairing and Internet rendezvous/relay configuration
- [ ] Consent-based screen sharing
- [ ] User-enabled Accessibility input control
- [ ] User-selected bidirectional file transfer
- [ ] Two-device test over different Internet networks

**This is not yet a working remote-control release.** The current app is a starter shell. Do not install or describe it as a complete remote support tool.

## Continue implementation in AntiGem

Open this repository in AntiGem and follow **[ANTIGEM_HANDOFF.md](ANTIGEM_HANDOFF.md)** from top to bottom. The handoff contains product requirements, architecture decisions, Android privacy constraints, implementation phases, and acceptance tests.

## Architecture direction

Use the genuine [RustDesk client](https://github.com/rustdesk/rustdesk) and [RustDesk OSS server](https://github.com/rustdesk/rustdesk-server) as the remote desktop engine where feasible. Do not invent a fake transport or claim Internet remote control works without testing.

RustDesk is licensed under AGPL-3.0. Preserve its license and notices and comply with the corresponding-source obligations for modified distributions.

## Android privacy and consent

Screen capture must use Android MediaProjection and the system consent flow. Remote input must require the device owner's manual Accessibility opt-in and an explicit, visible authenticated session. Keep a persistent notification and immediate disconnect control. No covert capture or permission bypass.

## Build

Open the project in Android Studio or a compatible Android IDE and build the `app` module. GitHub Actions builds a debug APK on pushes and pull requests. A successful CI build alone does not establish that remote-control functionality works.

## License

GUARDIAN-specific code is intended to use Apache-2.0 unless a component requires another license. RustDesk-derived components remain subject to AGPL-3.0 and their upstream notices.
