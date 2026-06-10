import 'package:flutter/material.dart';
import 'package:intercom_flutter/intercom_flutter.dart';

const intercomAppId = String.fromEnvironment('INTERCOM_APP_ID');
const intercomIosApiKey = String.fromEnvironment('INTERCOM_IOS_API_KEY');
const intercomAndroidApiKey =
    String.fromEnvironment('INTERCOM_ANDROID_API_KEY');

Future<void> main() async {
  WidgetsFlutterBinding.ensureInitialized();
  assert(intercomAppId.isNotEmpty,
      'Missing Intercom keys. Run with --dart-define-from-file=.env');
  await Intercom.instance.initialize(
    intercomAppId,
    iosApiKey: intercomIosApiKey,
    androidApiKey: intercomAndroidApiKey,
  );
  await Intercom.instance.loginUnidentifiedUser();
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(home: HomePage());
  }
}

class HomePage extends StatelessWidget {
  const HomePage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('intercom_flutter repro')),
      body: Center(
        child: ElevatedButton(
          onPressed: () => Intercom.instance.displayMessenger(),
          child: const Text('Show messenger'),
        ),
      ),
    );
  }
}
