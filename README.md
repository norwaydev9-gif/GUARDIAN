# GUARDIAN

GUARDIAN is an Android-to-Android remote assistance project. The first milestone establishes a native Android client and a reproducible APK build; subsequent milestones add consent-based screen sharing, remote input, app navigation and file transfer.

## Current status

- [x] Android project scaffold
- [x] GitHub Actions debug APK workflow
- [ ] Explicit device pairing and session authentication
- [ ] Screen sharing using Android MediaProjection
- [ ] Remote touch through Android AccessibilityService (user-enabled)
- [ ] File transfer with user-selected files
- [ ] RustDesk interoperability / OSS server deployment

**Important:** Android requires visible user consent for screen capture and user-enabled Accessibility permissions for remote interaction. GUARDIAN is not designed for covert monitoring, hidden capture, or bypassing Android security controls.

## Build

Open this repository in Android Studio or a compatible Android IDE and build the `app` module. GitHub Actions also builds a debug APK on pushes and pull requests.

## Architecture

- Android client: Kotlin, native Android APIs.
- Session layer: authenticated, encrypted peer connection (to be implemented).
- Relay / rendezvous: planned RustDesk OSS server integration; no server credentials are bundled.
- Permissions: explicit pairing, MediaProjection consent, and Accessibility opt-in.

## License

The GUARDIAN source code will use Apache-2.0 unless a later component requires another license. RustDesk is separately licensed under AGPL-3.0; any integration or derivative distribution must preserve its license and comply with its corresponding source-distribution obligations.
