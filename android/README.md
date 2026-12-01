# Hydra Android Port (prototype)

This directory contains an Android-native prototype and CI APK build for exploring a port of Windscribe Hydra.

**Not a working VPN/forwarder yet.** The app currently provides an Android UI scaffold and profile text import/display. It does not configure routes, forward UDP, integrate WireGuard/AmneziaWG, or establish a VPN tunnel. The Android `VpnService` integration is deliberately a placeholder pending a protocol/core design.

## Build

Build with Android Studio or Gradle:

```bash
cd android
./gradlew assembleDebug
```

## Roadmap

- [x] Android project and APK CI scaffold
- [x] Basic UI and profile text import
- [ ] Define Android-compatible Hydra protocol/core API
- [ ] Implement a reviewed userspace tunnel and lifecycle
- [ ] Route management, DNS, IPv4/IPv6, MTU and leak tests
- [ ] Compatibility and device testing

The existing Hydra scripts and Linux networking configuration are not directly portable to Android; Android requires a supported userspace approach and VPN permissions.
