# intercom_flutter repro

Minimal Flutter project (created with Flutter 3.44.1) to reproduce an issue with
[intercom_flutter](https://pub.dev/packages/intercom_flutter) 9.6.10.

The first commit is the untouched `flutter create` template — diff against it to
see exactly what was added for Intercom.

## Setup

1. Copy `env.example` to `.env` and fill in your Intercom keys
   (or use the `.env` provided privately):

   ```
   INTERCOM_APP_ID=...
   INTERCOM_IOS_API_KEY=ios_sdk-...
   INTERCOM_ANDROID_API_KEY=android_sdk-...
   ```

2. Run with the env file:

   ```sh
   flutter pub get
   flutter run --dart-define-from-file=.env
   ```

The keys are read in [lib/main.dart](lib/main.dart) via `String.fromEnvironment`
and passed to `Intercom.instance.initialize()`.

## What's configured

- `intercom_flutter: ^9.6.10` in pubspec.yaml
- Android: `MainActivity` extends `FlutterFragmentActivity`, `INTERNET` permission,
  and `MyApp` (custom `Application`) calls `IntercomFlutterPlugin.initSdk` in
  `onCreate` with keys read from `.env` via Gradle `BuildConfig`
- iOS: deployment target 15.0, `NSPhotoLibraryUsageDescription` in Info.plist

## Steps to reproduce

1. Launch the app — Intercom is initialized and an unidentified user is logged
   in automatically on startup.
2. Tap **Show messenger**.

<!-- TODO: describe the actual issue / expected vs actual behavior here -->
