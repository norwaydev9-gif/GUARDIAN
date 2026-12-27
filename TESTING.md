# GUARDIAN test checklist

## Automated (CI)

- [ ] gradle testDebugUnitTest assembleDebug succeeds.
- [ ] APK artifact guardian-debug-apk is present on the workflow run.

The session-gate unit tests validate only local approval-state rules. They do
not validate a network connection, RustDesk integration, screen streaming,
remote input, or file transfer.

## Physical Android tests

Record Android version, device model, commit SHA, and result for each test.

- [ ] Install debug APK on two Android devices.
- [ ] Confirm app opens and dashboard remains usable on both devices.
- [ ] On controlled device, deny MediaProjection; verify capture does not start.
- [ ] Grant MediaProjection; verify persistent GUARDIAN notification appears.
- [ ] Stop capture from GUARDIAN and verify notification and capture stop.
- [ ] Revoke projection from Android system UI; verify service stops.
- [ ] Open Accessibility settings; confirm service is opt-in and can be disabled.
- [ ] Verify no remote input can occur before local approval.
- [ ] Pair both devices over different networks using genuine RustDesk clients
      and the configured self-hosted server.
- [ ] Verify screen viewing, input, both file-transfer directions, cancellation,
      disconnect, and reconnect separately.
- [ ] Confirm disconnect immediately stops input and screen transmission.

Do not mark the project release-ready until all applicable physical tests pass.
