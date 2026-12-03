# Aadil Virtual (open-source shell)

Open-source Android app shell for Aadil Virtual, package `com.aadil.virtual`.
Source is MIT-licensed, as published by its author (see LICENSE).

## Not included / not open source
- `app/src/main/jniLibs/arm64-v8a/libAadilVirtual.so` is the author's prebuilt
  native library. It is used unchanged and is not covered by the MIT license.
  Its source is not published.
- The engine (`engine.jar` and related components) is downloaded at runtime and
  is not part of this repository.
- Device verification is handled by the server as before; this repo does not
  change that flow.

## Status
- Generated from the original APK with jadx. Some decompiled code may not compile
  without manual fixes; the build is still being stabilised.

## Build
    ./gradlew assembleDebug
