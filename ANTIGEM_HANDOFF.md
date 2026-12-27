# ANTIGEM HANDOFF — GUARDIAN

Repository: https://github.com/norwaydev9-gif/GUARDIAN
Target: Android-to-Android remote assistance over the public Internet.

## Latest implementation state

The app now has a single **Configurar GUARDIAN** entry point. It requests Android 13+ notification permission when needed, then launches the official MediaProjection consent dialog. Current notification permission state is displayed. A file picker remains user-triggered and uses SAF.

Important Android limits:
- There is no universal silent Android permission.
- The user of the controlled device must accept each system-controlled permission.
- MediaProjection requires fresh user consent for every new screen-capture session; never persist or reuse its token as permanent approval.
- Accessibility is not requested during onboarding because the current service has no remote-input implementation. Add its explicit Settings opt-in only alongside a real, clearly disclosed remote-control feature.
- Do not automate system dialogs, bypass Settings, hide capture, or collect messages.

## Existing components

- Kotlin dashboard and one-entry onboarding flow in app/src/main/java/dev/guardian/remote/MainActivity.kt.
- MediaProjection foreground capture service with persistent notification and stop path.
- SAF document picker; selected file bytes are not transferred.
- Accessibility service is declared but does not collect events or perform gestures.
- SessionGate is a local approval-state guard, not a transport/authentication protocol.
- server/ contains RustDesk Server OSS Docker Compose template and deployment guide.
- docs/RUSTDESK_ANDROID_INTEGRATION.md explains the missing Flutter/Rust/JNI client engine.
- CI builds a debug APK and runs JVM tests.

## Product requirements

GUARDIAN must provide explicit pairing, remote screen viewing, remote touch/navigation with device-owner Accessibility opt-in, authenticated visible sessions, user-selected file transfer, Internet connectivity, visible session state, immediate disconnect, and Portuguese-first UI.

## Non-negotiable privacy rules

- MediaProjection with Android system consent for every new capture session.
- No hidden capture, silent recording, permission bypass, or persistence after revocation.
- Accessibility must be explicitly enabled by the device owner, with clear disclosure.
- Authenticated, visible session approval on the controlled device.
- Persistent foreground notification during capture/control.
- Immediate disconnect and stop of capture.
- SAF only; no broad storage access when file picker is sufficient.
- Never embed secrets or private relay keys.

## Architecture decision

Use the genuine RustDesk Android client where feasible. Preserve AGPL-3.0 notices and corresponding-source obligations. Upstream: https://github.com/rustdesk/rustdesk. Server: https://github.com/rustdesk/rustdesk-server.

## Definition of done

Do not mark complete until two Android devices on different Internet connections pair with explicit approval, establish a secure session, view the controlled screen, send touch input with owner opt-in, transfer selected files in both directions, and disconnect immediately. Record each physical test separately.

## Working rules

Work directly in this repository. Build and test every change. Do not claim that streaming, remote taps, file transfer, or two-network access work until implemented and tested. Report exact blockers and do not substitute a prompt for implementation.
