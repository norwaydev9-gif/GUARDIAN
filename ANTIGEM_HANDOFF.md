# ANTIGEM HANDOFF — COMPLETE GUARDIAN

You are AntiGem running on the user's Android Linux environment. Continue work in this repository; do not merely explain what should be done. Inspect the current files and Git history first, then implement, build, test, and report concrete results.

Repository: https://github.com/norwaydev9-gif/GUARDIAN
Target: Android-to-Android remote assistance over the public Internet.
Primary user device for testing: Samsung Galaxy A23, Android 14, One UI 6.1, ARM64, 4 GB RAM.
The app must also support other Android devices wherever the Android platform permits.

## Work already committed on main

Before starting another implementation pass, inspect these current components:

- Native Kotlin dashboard, MediaProjection consent flow, foreground capture
  service, and stop path are in app/src/main.
- The user-selected SAF file picker is present, but no file bytes are sent.
- Accessibility is declared as opt-in but currently performs no remote input.
- SessionGate is a local approval-state guard with JVM unit tests; it is not a
  transport or authentication protocol.
- server/ contains a RustDesk Server OSS Docker Compose template and deployment
  guide. It still needs a public VPS, DNS/IP, firewall setup, and deployment.
- docs/RUSTDESK_ANDROID_INTEGRATION.md documents why the genuine Flutter/Rust/JNI
  client engine is not part of this Kotlin shell yet and the upstream fork path.
- .github/workflows/android.yml runs unit tests and builds a debug APK, validates
  the Compose file, and uploads guardian-debug-apk when the workflow succeeds.
- TESTING.md contains the two-device acceptance checklist.

Do not re-add a fake local pairing PIN. Do not claim that the current app streams
frames, performs remote taps, or transfers files. A GitHub Actions run was verified
on 2026-12-27: run 52060061656 completed successfully, including unit tests,
Compose validation, and debug APK build. Artifact `guardian-debug-apk` was uploaded
(2,285,861 bytes; expires 2027-01-10). The APK has not been downloaded or installed
on a physical device, and no physical-device or two-network test has been confirmed.

## Product requirements

GUARDIAN must provide:
1. Explicit device pairing with a one-time code or QR code.
2. Remote screen viewing.
3. Remote touch / navigation, subject to the controlled device's explicit Android Accessibility opt-in.
4. App navigation and interaction only during an authenticated, visible support session.
5. File transfer using Android's Storage Access Framework and user-selected files.
6. Internet connectivity, not only same-Wi-Fi/LAN.
7. A clear connected/disconnected state, visible session indicator, and an immediate disconnect control.
8. Reconnection/error states that do not silently start a session.
9. A usable Portuguese-first interface.
10. A reproducible APK build and a clear installation/testing guide.

## Non-negotiable Android/privacy rules

- Screen capture must use Android MediaProjection and its system consent dialog.
- Do not attempt hidden capture, silent recording, permission bypass, persistence after revocation, or covert monitoring.
- AccessibilityService must be declared with a clear description and enabled manually by the device owner in Android Settings.
- Remote control must require an explicit, authenticated, visible session on the controlled device.
- Show a persistent foreground notification while screen capture or remote control is active.
- Provide a prominent disconnect/stop action and stop all capture immediately when consent/session ends.
- Never request broad storage access when SAF document/file pickers are sufficient.
- Never hard-code passwords, tokens, relay keys, or private server credentials in source code or APKs.

## Architecture decision

Use the real RustDesk Android implementation as the remote desktop engine where technically and legally feasible. Do not build a fake screen-sharing UI or a toy custom protocol and call it complete.

Upstream:
- Client: https://github.com/rustdesk/rustdesk
- Server: https://github.com/rustdesk/rustdesk-server
- Android docs: https://rustdesk.com/docs/en/client/android/

First inspect the upstream Android build instructions, supported Android APIs, Rust/native dependencies, and AGPL-3.0 obligations. Prefer a genuine fork/integration of the upstream Android client rather than reimplementing its transport, NAT traversal, encryption, codec, and input pipeline.

If full upstream integration cannot be completed in this environment, do not conceal that limitation. Complete every independent task possible, leave exact reproducible commands, and report the remaining blocker precisely.

## Required implementation phases

### Phase A — repository and build audit
- Inspect every existing file and workflow.
- Check Gradle / Android Gradle Plugin compatibility, SDK availability, and CI.
- Build the current project before changing it; capture exact errors.
- Keep the package ID `dev.guardian.remote` unless a documented reason requires changing it.

### Phase B — app shell and permissions
- Implement a polished, responsive, Portuguese-first Android UI.
- Include device identity, pairing entry/QR flow, session status, screen-share consent, file transfer entry, settings, and disconnect.
- Add only permissions required by the real implementation.
- Implement foreground-service notification and Android 14+ media-projection service type correctly.
- Add AccessibilityService only when the real input path needs it; include user-readable service metadata and settings flow.
- Use SAF for file selection and transfer.

### Phase C — genuine remote engine
- Integrate or fork the upstream RustDesk Android client and its supported native components.
- Keep upstream license files, copyright notices, and attribution intact.
- Because RustDesk is AGPL-3.0, comply with source-offer and corresponding-source requirements for distributed modified binaries. Do not relabel RustDesk-derived code as Apache-only.
- Configure custom rendezvous/relay server fields in the app UI or a safe config file. Do not embed private keys.
- Use an authenticated encrypted session. Pairing must be explicit and revocable.
- If server infrastructure is required, provide a documented RustDesk OSS server deployment using the official server project. Do not claim public-Internet connectivity works until tested against reachable hbbs/hbbr endpoints.

### Phase D — file transfer and interaction
- Transfer only files explicitly selected by the user.
- Show file name, size, direction, progress, success/failure, and cancel action.
- Confirm overwrite or duplicate-name behavior.
- Ensure remote input cannot be sent before the controlled device accepts the session.
- Handle Android version/device capability differences cleanly.

### Phase E — tests and release
- Add unit/instrumentation tests for pairing validation, session state, permission denial, disconnect, and file transfer state.
- Run Gradle tests and assembleDebug; fix all compile errors. The current CI run 52060061656 passed these steps.
- Run lint where feasible.
- Add GitHub Actions CI for build and tests.
- Produce an installable debug APK as a workflow artifact. Do not say it is tested on a physical phone unless it was.
- Update README with build instructions, permission explanations, server setup, known limitations, and exact test status.
- Add a manual test checklist for two Android phones on different networks.

## Definition of done

Do not mark GUARDIAN complete merely because the project compiles or displays a home screen.

The project is complete only when two Android devices on different Internet connections can pair with explicit approval, establish a secure session, view the controlled screen, send touch input with the owner's Accessibility opt-in, transfer a user-selected file in both directions, and disconnect immediately. Test and record each capability separately.

## Working rules

- Work directly in this repository and commit coherent changes.
- Preserve the user's existing project and do not overwrite unrelated files.
- Do not stop after writing a plan: implement what is possible.
- Do not ask the user to repeat requirements already written here.
- If credentials, VPS/server access, physical second device, or a permission approval is needed, leave a clear placeholder and continue all independent work.
- At the end, report: files changed, commits, build/test results, APK artifact link if one exists, what works, what does not, and the exact next action for the user.
