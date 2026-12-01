# Agent instructions

- Do not claim this prototype connects or forwards traffic; it currently does not.
- Prioritize a small, testable userspace core and documented security model.
- Do not run shell commands requiring root or assume Linux nftables exists on Android.
- Validate profile parsing and routing behavior with tests; never silently drop or leak traffic.
- Before claiming release readiness, verify the CI APK artifact and device testing.
