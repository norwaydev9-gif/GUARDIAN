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
- [x] Local session approval gate with unit tests
- [x] RustDesk Server OSS Docker Compose deployment template and setup guide
- [x] Physical-device acceptance checklist
- [x] AntiGem implementation handoff

## Not yet implemented / not yet verified

- [ ] Genuine RustDesk Android client engine integration (Flutter + Rust/JNI upstream build)
- [ ] Authenticated pairing and Internet rendezvous/relay
- [ ] Sending captured frames to a remote peer
- [ ] Remote touch / gesture transport
- [ ] Bidirectional file transfer
- [ ] Two-device test over different Internet networks
- [x] GitHub Actions CI verified: unit tests, Compose validation, and debug APK build passed on 2026-12-27 (run 52060061656)
- [x] `guardian-debug-apk` artifact uploaded by CI (2,285,861 bytes; expires 2027-01-10)
- [ ] APK downloaded and installed/tested on a physical Android device
- [ ] Physical-device test on Android 14

**This is not yet a complete remote-control release.** The CI build is green, but it only validates the current Android shell and unit tests; it does not validate a remote session. The current capture service obtains frames locally after the Android consent dialog, but it does not transmit them. The previous local demonstration PIN has been removed; no pairing code is shown until a real pairing engine exists.

## Server deployment

The official RustDesk Server OSS deployment template is in server/. Follow
server/README.md; it requires a public VPS, DNS/IP, and firewall configuration.
This deploys only the rendezvous/relay server, not the missing Android client engine.

## Tests

See TESTING.md. The local session-gate tests cover approval-state logic only;
they do not provide network transport or remote control.

## Continue in AntiGem

See [ANTIGEM_HANDOFF.md](ANTIGEM_HANDOFF.md) for the full implementation requirements, architecture direction, privacy constraints, and acceptance tests. AntiGem should continue implementation in this repository rather than recreate the project.

## Genuine Android engine integration

See [docs/RUSTDESK_ANDROID_INTEGRATION.md](docs/RUSTDESK_ANDROID_INTEGRATION.md) for the upstream Flutter/Rust/JNI build requirements and the recommended fork strategy. This is not yet integrated into this Kotlin shell.

## Architecture direction

Integrate the genuine [RustDesk client](https://github.com/rustdesk/rustdesk) and [RustDesk OSS server](https://github.com/rustdesk/rustdesk-server) where feasible. Do not invent a fake transport or claim Internet remote control works without testing.

RustDesk is licensed under AGPL-3.0. Preserve its license and notices and comply with the corresponding-source obligations for modified distributions.

## Android privacy

Screen capture uses Android MediaProjection and explicit system consent. Remote input must require the device owner's manual Accessibility opt-in and an explicit, visible authenticated session. Keep a persistent notification and immediate disconnect control. No covert capture or permission bypass.

## Build

Open the project in Android Studio or a compatible Android IDE and build the `app` module. GitHub Actions builds a debug APK on pushes and pull requests. A successful CI build alone does not establish that remote-control functionality works.

## License

GUARDIAN-specific code is intended to use Apache-2.0 unless a component requires another license. RustDesk-derived components remain subject to AGPL-3.0 and upstream notices.
