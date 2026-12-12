HYPEROS-INSPIRED ANDROID STARTER — VERSION 1.1

WHAT'S INCLUDED
- Three in-app screens: Home, Control Centre preview, and Settings preview.
- Rounded cards, soft neutral background, blue accents, and bottom navigation.
- Tap-to-toggle demo tiles. These toggles only change their appearance inside this app.
- No root access, firmware flashing, bootloader changes, device-admin access, or system-setting permissions.

ANDROID SDK CONFIGURATION
- minSdk = 23 (Android 6.0 Marshmallow)
- targetSdk = 23
- compileSdk = 35

Why compileSdk is 35: compileSdk is the API level used to compile the app. It does not set the oldest supported Android version. minSdk=23 allows installation on Android 6.0 and newer. targetSdk=23 sets the app's Android behavior compatibility target. A modern compile SDK is used to keep the Android Gradle Plugin setup current.

OPENING THE PROJECT
1. Extract this ZIP.
2. Open the extracted folder in Android Studio (Open, not Import Project).
3. Use JDK 17 when prompted and allow Gradle sync to complete.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Test the APK on an emulator or spare device before installing it on your main phone.

SAFETY AND SCOPE
This is an independent app with a HyperOS-inspired visual design. It does not install Xiaomi HyperOS, replace the phone launcher automatically, or reproduce system-level quick settings. The Control Centre screen is an in-app visual demo, not the real Android system panel. The app does not request special permissions and cannot change Wi-Fi, Bluetooth, airplane mode, or other system radios.

BUILD NOTE
This archive contains the Android Studio source project, not a prebuilt APK. Gradle/Android SDK components must be available in Android Studio to compile it.
