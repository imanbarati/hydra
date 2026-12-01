# Android port handoff

## Scope
This PR is a starter scaffold only. It adds a basic Android app, profile text import, a placeholder VpnService declaration and a CI job that attempts a debug APK build.

## Explicit limitations
- No tunnel is created (no TUN interface).
- No packet forwarding, WireGuard/AmneziaWG integration, DNS handling or routing.
- Imported content is text only; there is no profile parser or persistence yet.
- CI/build status must be verified by GitHub Actions before claiming a successful APK.

## Suggested next steps
1. Review the upstream Hydra architecture, scripts, profile schema and license.
2. Define a protocol/core abstraction suitable for Android and decide whether to reuse or port a userspace WireGuard implementation.
3. Design tunnel lifecycle, VPN consent, kill-switch/leak protection, route/DNS/MTU handling, IPv6 and foreground service requirements.
4. Add protocol parsing and unit tests before implementing packet forwarding.
5. Test on real Android devices and validate security/privacy behavior.
