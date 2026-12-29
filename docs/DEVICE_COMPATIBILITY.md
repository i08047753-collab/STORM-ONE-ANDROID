# STORM ONE — Device Compatibility

## Target Device

- Device: Samsung Galaxy A02
- Model: SM-A022F
- Current OS: Android 11
- Build: A022FXXS3BWH1
- Storage: 32 GB
- SoC: MediaTek MT6739

## Current Status

Device compatibility research is in progress.

No custom ROM or system image has been validated yet.

## Hardware Research

The following components must be identified and verified:

- Display and touchscreen
- GPU and graphics drivers
- Wi-Fi and Bluetooth
- Mobile network and SIM
- Camera
- Audio
- GPS and location
- Sensors
- Battery and charging
- Storage
- Boot and recovery

## Required Verification

Before building or installing STORM ONE:

1. Identify the exact device variant.
2. Locate reliable device kernel sources.
3. Identify the device tree and vendor components.
4. Verify AOSP version compatibility.
5. Verify bootloader and recovery compatibility.
6. Establish a safe recovery procedure.
7. Test hardware support before daily use.

## Safety Requirements

- Preserve the original firmware.
- Do not install unverified system images.
- Do not modify boot or recovery partitions during research.
- Never assume that another Galaxy A02 variant is compatible.
- Keep a verified recovery path before any future installation.

## Development Decision

STORM ONE will use AOSP as its initial technical foundation, with its own STORM interface, services, applications, and G9 assistant.

**Status: Research phase.**
