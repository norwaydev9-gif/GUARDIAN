# RustDesk Android engine integration

## Current status

GUARDIAN is currently a native Kotlin shell. It does not contain the RustDesk
Flutter client, the Rust session engine, Flutter-Rust bridge, or the upstream
Android JNI library. The self-hosted hbbs/hbbr configuration is only the
rendezvous/relay backend; it cannot make this Kotlin app into a RustDesk client.

Do not add a raw TCP/WebSocket substitute and describe it as RustDesk. The
client protocol, NAT traversal, cryptography, codecs, input handling, and
session lifecycle must come from the real upstream implementation.

## Upstream build shape

The upstream Android client is a Flutter application backed by Rust native
code. Its Android build pipeline includes:

1. Flutter SDK and Dart package resolution.
2. Android SDK and NDK for the selected ABI.
3. Rust toolchain plus cargo-ndk and bindgen.
4. Building the upstream Rust library for the Android target.
5. Copying the resulting liblibrustdesk.so into the matching
   flutter/android/app/src/main/jniLibs/<abi>/ directory, together with the
   matching libc++_shared.so.
6. Building the Flutter Android APK for that ABI.

The upstream F-Droid build script and upstream Android workflow are the
authoritative references for version pins, patches, build flags, and ABI
matrices. Do not guess versions or substitute arbitrary prebuilt native
libraries.

## Integration choices

Preferred route: make GUARDIAN a maintained, clearly branded fork of the
upstream RustDesk Android client. Bring the upstream Flutter/Rust source and
license notices into this repository, then adapt the app identity, Portuguese
UX, server configuration flow, visible consent and disconnect UX. This is more
reliable than embedding a Flutter activity and its JNI runtime into the
current standalone Kotlin application.

Alternative route: keep the Kotlin shell as a separate launcher/controller
and install the genuine RustDesk Android client as a companion app. This is
not a single-app GUARDIAN experience and must be labelled as such.

## Android JNI constraints

Follow the current upstream AGENTS.md guidance when changing JNI bindings.
In particular, the upstream JNI exports are tied to the expected FFI Kotlin
class/package names. Moving those classes without changing the Rust JNI
exports causes UnsatisfiedLinkError. Methods called from Rust must be kept
from R8 renaming where required.

## Required integration work

- Pin an upstream RustDesk release or commit and record it.
- Import the complete upstream source with its original AGPL-3.0 license,
  notices, and copyright headers.
- Adapt branding and Portuguese UI without removing attribution.
- Configure ID server, relay server and public server key through a user-editable
  settings screen. Never embed the private server key.
- Verify Android MediaProjection consent and Accessibility opt-in flows remain
  visible and revocable.
- Connect GUARDIAN's session approval UI to the real upstream session lifecycle.
- Test screen viewing, remote input, file transfer, disconnect, and reconnect
  on two Android devices over different networks.
- Publish the corresponding source for any distributed AGPL-modified binary.

## Upstream references

- https://github.com/rustdesk/rustdesk
- https://github.com/rustdesk/rustdesk/blob/master/flutter/build_fdroid.sh
- https://github.com/rustdesk/rustdesk/blob/master/.github/workflows/flutter-build.yml
- https://github.com/rustdesk/rustdesk/blob/master/AGENTS.md
- https://rustdesk.com/docs/en/client/android/

This document is an integration specification, not evidence that the engine
has already been integrated or that remote sessions currently work.
