# GUARDIAN

GUARDIAN is an Android-to-Android remote assistance project targeting support sessions over the public Internet.

## Implemented in the current branch

- [x] Native Android/Kotlin app shell and Portuguese-first dashboard
- [x] GitHub Actions debug APK workflow
- [x] Android MediaProjection consent flow
- [x] Foreground media-projection service with persistent notification
- [x] Stop/release path for screen capture
- [x] User-selected document picker (Storage Access Framework)
- [x] Explicit Accessibility settings entry point and opt-in service declaration
- [x] AntiGem implementation handoff

## Not yet implemented / not yet verified

- [ ] RustDesk Android engine integration
- [ ] Authenticated pairing and Internet rendezvous/relay
- [ ] Sending captured frames to a remote peer
- [ ] Remote touch / gesture transport
- [ ] Bidirectional file transfer
- [ ] Two-device test over different Internet networks
- [ ] Physical-device test on Android 14

**This is not yet a complete remote-control release.** The current capture service obtains frames locally after the Android consent dialog, but it does not transmit them. The pairing code currently displayed by the UI is local demonstration data and does not pair devices.

## Continue in AntiGem

See [ANTIGEM_HANDOFF.md](ANTIGEM_HANDOFF.md) for the full implementation requirements, architecture direction, privacy constraints, and acceptance tests. AntiGem should continue implementation in this repository rather than recreate the project.

## Architecture direction

Integrate the genuine [RustDesk client](https://github.com/rustdesk/rustdesk) and [RustDesk OSS server](https://github.com/rustdesk/rustdesk-server) where feasible. Do not invent a fake transport or claim Internet remote control works without testing.

RustDesk is licensed under AGPL-3.0. Preserve its license and notices and comply with the corresponding-source obligations for modified distributions.

## Android privacy

Screen capture uses Android MediaProjection and explicit system consent. Remote input must require the device owner's manual Accessibility opt-in and an explicit, visible authenticated session. Keep a persistent notification and immediate disconnect control. No covert capture or permission bypass.

## Build

Open the project in Android Studio or a compatible Android IDE and build the `app` module. GitHub Actions builds a debug APK on pushes and pull requests. A successful CI build alone does not establish that remote-control functionality works.

## License

GUARDIAN-specific code is intended to use Apache-2.0 unless a component requires another license. RustDesk-derived components remain subject to AGPL-3.0 and upstream notices.
