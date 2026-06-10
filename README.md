# init_intercom_flutter — duplicate app instances in Recents

Minimal Flutter project (created with Flutter 3.44.1) to reproduce an issue with
[intercom_flutter](https://pub.dev/packages/intercom_flutter) 9.6.10.

The first commit is the untouched `flutter create` template — diff against it to
see exactly what was added for Intercom.

## The issue

The Flutter template ships `MainActivity` with this default in
`AndroidManifest.xml`:

```xml
android:taskAffinity=""
```

This is Flutter's mitigation for the
[StrandHogg vulnerability](https://docs.flutter.dev/release/breaking-changes/android-projects-task-affinity)
and has been the default for new projects for a while.

Because `MainActivity` has an empty task affinity while the Intercom SDK's
activities (e.g. `IntercomRootActivity`) declare none — so they inherit the
package-name affinity — Android places the Intercom messenger in a **separate
task**. The result: after opening the messenger, **two instances of the app
appear in the Recent Apps screen**, one for the Flutter activity and one for
the Intercom UI.

| Expected | Actual |
| --- | --- |
| One app entry in Recents | Two app entries in Recents |



Removing `android:taskAffinity=""` makes the duplication go away, but that
reopens the StrandHogg vulnerability, so it isn't a real option.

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

1. Run on an Android device or emulator — Intercom is initialized and an
   unidentified user is logged in automatically on startup.
2. Tap **Show messenger** — the Intercom messenger opens.
3. Open the Recent Apps screen — the app appears **twice**: one card for the
   Flutter activity and one for the Intercom messenger.
