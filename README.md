# VeckoWidget

A small Android home screen widget that shows the current week number in
Swedish, for example "Vecka 51". Weeks follow ISO 8601: they start on Monday,
and week 1 is the first week with at least four days in the new year.

The widget takes up one home screen cell and requires Android 7.0 (API 24) or
newer.

## Compile

You need:

- A full JDK, version 17 or newer (a runtime-only JRE is not enough). On
  Ubuntu: `sudo apt install openjdk-21-jdk`
- The Android SDK with platform API 37 and build tools 36.0.0. Install them
  with the SDK Manager in Android Studio, or on the command line:

  ```sh
  sdkmanager "platforms;android-37.0" "build-tools;36.0.0" "platform-tools"
  ```

Tell Gradle where the SDK is, either by setting `ANDROID_HOME` or by creating
a file named `local.properties` in the project root:

```properties
sdk.dir=/path/to/Android/Sdk
```

If you have several Java versions installed, point `JAVA_HOME` at the JDK.
Then build:

```sh
./gradlew assembleDebug
```

Gradle itself is downloaded automatically on the first run. The APK ends up in
`app/build/outputs/apk/debug/app-debug.apk`.

You can also open the project folder in Android Studio and build it there.

`./gradlew assembleRelease` builds a release APK. It is unsigned and must be
signed with your own key before it can be installed.

## Install

1. Enable **USB debugging** under Developer options on the phone and connect it
   to the computer.
2. Install the APK:

   ```sh
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

   If this fails with `INSTALL_FAILED_UPDATE_INCOMPATIBLE`, a version signed
   with another key is already installed. Remove it first with
   `adb uninstall com.mozoft.hellowidget`.
3. Long-press an empty spot on the home screen, choose **Widgets**, find
   **Veckonummer** and drag it to the home screen.

The app has no icon in the app list; it consists only of the widget.

## Updates

The widget refreshes every 30 minutes, the shortest interval Android allows for
this kind of update. A new week can therefore show up a little late on Monday,
especially if the phone has been asleep.

## License

[MIT](LICENSE)
