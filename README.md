# Aadil Virtual (Gradle port)

Decompiled with jadx from the original APK. Package: com.aadil.virtual (unchanged).

## Build
1. Set the SDK path: `echo "sdk.dir=$ANDROID_HOME" > local.properties`
2. Generate the wrapper once: `gradle wrapper --gradle-version 8.9`
3. `./gradlew assembleDebug`

APK: app/build/outputs/apk/debug/app-debug.apk

## Known gaps
- app/src/main/java/p000/ holds about 4,400 obfuscated classes from jadx. They may not compile without manual fixes.
- Classes under com.aadil.gamespace (VPN service, daemon, proxy activities) are declared in the manifest but are not in the APK. The app downloads its engine at runtime.
- libAadilVirtual.so is prebuilt, with no source.
- Library code (OkHttp, Firebase, AndroidX, Glide, Material) comes from Gradle dependencies, not from decompiled sources.
- No app logic or device-verification code has been changed.
