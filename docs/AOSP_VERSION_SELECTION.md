# STORM ONE — AOSP Version Selection

## Target Device
- Device: Samsung Galaxy A02
- Model: SM-A022F
- SoC: MediaTek MT6739
- Current firmware: Android 11
- Current build: A022FXXS3BWH1

## Official AOSP Information

As of 29 December 2026:

- Latest major AOSP release: Android 17.
- Latest published release branch: android17-qpr2-release.
- Recommended manifest reference: android-latest-release.

Official sources:
- https://source.android.com/
- https://source.android.com/docs/whatsnew/site-updates
- https://source.android.com/docs/setup/contribute/release-lifecycle

## Candidate Versions

| Version | Role | Status |
|---|---|---|
| Android 11 | Existing device baseline | REFERENCE |
| Android 14 | Intermediate compatibility candidate | NOT TESTED |
| Android 16 | Newer compatibility candidate | NOT TESTED |
| Android 17 | Latest platform candidate | NOT TESTED |

## Compatibility Requirements

Before selecting a version, verify:

1. Kernel compatibility.
2. Device Tree compatibility.
3. Vendor blobs and proprietary HAL availability.
4. 32-bit userspace requirements.
5. GPU and graphics driver support.
6. Camera, audio, Wi-Fi, Bluetooth and mobile network support.
7. Boot image and partition compatibility.
8. Security and update requirements.

## Selection Policy

The newest AOSP version is not automatically the best choice.

The selected version must be supported by verified device components and a realistic hardware integration path.

Compilation alone does not prove that the operating system can boot or operate correctly on the device.

## Current Decision

Selected AOSP version: NOT SELECTED

Latest official AOSP reference: Android 17 QPR2

Device compatibility: NOT VERIFIED

Hardware integration: NOT VERIFIED

Production readiness: NOT READY

## Next Action

Investigate the official Samsung kernel source and determine which device components can realistically be reused.
