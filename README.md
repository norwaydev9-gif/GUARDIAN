# GUARDIAN

GUARDIAN is an Android-to-Android remote assistance project targeting support sessions over the public Internet.

## Implemented in the current branch

- [x] Native Android/Kotlin app shell and Portuguese-first dashboard
- [x] GitHub Actions debug APK workflow
- [x] Single-entry onboarding button that starts the official Android permission flow
- [x] Android 13+ notification permission request, with current grant state displayed
- [x] Android MediaProjection consent flow for each screen-sharing session
- [x] Foreground media-projection service with persistent notification
- [x] Stop/release path for screen capture
- [x] User-selected document picker (Storage Access Framework)
- [x] Explicit Accessibility service declaration; not enabled/requested until a real remote-input engine uses it
- [x] Local session approval gate with unit tests
- [x] RustDesk Server OSS Docker Compose deployment template and setup guide
- [x] Physical-device acceptance checklist
- [x] AntiGem implementation handoff

## Android permission model

The **Configurar GUARDIAN** button begins the setup flow. Android permissions are independent: Android 13+ notification permission is requested when needed, then the Android screen-capture consent dialog is shown. The user of the controlled phone must accept the system dialog. The document picker grants access only to the document explicitly selected.

Android does not provide a universal silent approval for notifications, screen capture, Accessibility, or files. MediaProjection consent is required again for each new capture session; it cannot be stored as a permanent approval. The app does not automate system dialogs, bypass Settings, or hide capture. A persistent foreground notification is shown while capture is active.

Accessibility is intentionally not part of the initial permission flow yet: the current service does not perform remote gestures, and requesting a powerful permission before its real function exists would be unnecessary. When remote input is integrated, the device owner will have to enable it through Android Settings.

## Not yet implemented / not yet verified

- [ ] Genuine RustDesk Android client engine integration (Flutter + Rust/JNI upstream build)
- [ ] Authenticated pairing and Internet rendezvous/relay
- [ ] Sending captured frames to a remote peer
- [ ] Remote touch / gesture transport
- [ ] Bidirectional file transfer
- [ ] Two-device test over different Internet networks
- [ ] APK installed/tested on a physical Android device
- [ ] Physical-device test on Android 14

**This is not yet a complete remote-control release.** A successful CI build validates the Android shell and unit tests only; it does not validate a remote session. The capture service obtains frames locally after Android consent, but does not transmit them. No pairing code is shown until a real pairing engine exists.

## Server deployment

The official RustDesk Server OSS deployment template is in server/. Follow server/README.md; it requires a public VPS, DNS/IP, and firewall configuration. This deploys only the rendezvous/relay server, not the missing Android client engine.

## Tests

See TESTING.md. The local session-gate tests cover approval-state logic only; they do not provide network transport or remote control.

## Continue in AntiGem

See [ANTIGEM_HANDOFF.md](ANTIGEM_HANDOFF.md) for implementation requirements, architecture direction, privacy constraints, and acceptance tests.

## Genuine Android engine integration

See [docs/RUSTDESK_ANDROID_INTEGRATION.md](docs/RUSTDESK_ANDROID_INTEGRATION.md) for upstream Flutter/Rust/JNI build requirements and the recommended fork strategy. This is not yet integrated into this Kotlin shell.

## Architecture direction

Integrate the genuine [RustDesk client](https://github.com/rustdesk/rustdesk) and [RustDesk OSS server](https://github.com/rustdesk/rustdesk-server) where feasible. Do not invent a fake transport or claim Internet remote control works without testing.

RustDesk is licensed under AGPL-3.0. Preserve its license and notices and comply with the corresponding-source obligations for modified distributions.

## Build

Open the project in Android Studio or a compatible Android IDE and build the `app` module. GitHub Actions builds a debug APK on pushes and pull requests. A successful CI build alone does not establish that remote-control functionality works.

## License

GUARDIAN-specific code is intended to use Apache-2.0 unless a component requires another license. RustDesk-derived components remain subject to AGPL-3.0 and upstream notices.
