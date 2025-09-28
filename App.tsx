/**
 * Sample React Native App
 * https://github.com/facebook/react-native
 *
 * @format
 */

import { useEffect, useState } from 'react';
import {
  Button,
  DeviceEventEmitter,
  Linking,
  NativeModules,
  Platform,
  requireNativeComponent,
  StatusBar,
  Text,
  useColorScheme,
  View,
} from 'react-native';
import { SafeAreaProvider } from 'react-native-safe-area-context';

const {
  TriggerVibration,
  ToastModule,
  FullSpectrumModule,
  CustomScreenModule,
} = NativeModules;

const NativeColorView = Platform.select({
  android: requireNativeComponent('NativeColorView'),
  // For iOS, you would require the iOS component name here
  default: View, // Fallback to a standard View for other platforms
});

function App() {
  const [message, setMessage] = useState('');

  const isDarkMode = useColorScheme() === 'dark';
  const onPress = () => {
    console.log('NNNNN PRESSED');
    TriggerVibration.start();
  };

  const showToast = () => {
    // console.log("NNNNNNNNNNNNNNNNNNNNN Linking.getInitialURL()", Linking.getInitialURL());
    ToastModule.show('This is a toast triggered from JS', 0);
  };

  const sendSms = () => {
    ToastModule.show('Sending sms....', 0);
    FullSpectrumModule.launchSmsIntent(
      '1234567890',
      `This is a message from the JS that we are using ${FullSpectrumModule.NATIVE_VERSION}`,
    );
  };

  const onLaunchCustomScreen = async () => {
    try {
      setMessage('Waiting for result from Custom Native Activity...');

      // 🔑 Call the Promise-based method
      const result = await CustomScreenModule.navigateToCustomScreen(
        'Hello from JavaScript!',
      );

      // This runs after the Native Activity returns a result
      setMessage(`PROMISE RESOLVED: ${result}`);
      ToastModule.show(result, 1); // Show a long toast with the result
    } catch (error: any) {
      // This runs if the promise is rejected (e.g., activity canceled)
      setMessage(`PROMISE REJECTED: ${error.code} - ${error.message}`);
    }
  };

  useEffect(() => {
    const eventListener = DeviceEventEmitter.addListener(
      'SmsIntentLaunched',
      eventMessage => {
        setMessage(`SmsIntentLaunched event is captured =>> ${eventMessage}`);
      },
    );

    const errorListener = DeviceEventEmitter.addListener(
      'SmsIntentLaunchFailed',
      eventMessage => {
        setMessage(`ERROR: ${eventMessage}`);
      },
    );

    return () => {
      eventListener.remove();
      errorListener.remove();
    };
  }, []);

  useEffect(() => {
    // 🔑 1. Listen for the native event you fired
    const subscription = DeviceEventEmitter.addListener(
      'hardwareBackPress',
      () => {
        // Logic to handle the back press (e.g., show an alert)
        ToastModule.show('Native back button pressed! Handling in JS...', 0);

        // Return TRUE to tell Android: "I consumed this event, don't close the app."
        return true;
      },
    );

    // 2. Cleanup
    return () => subscription.remove();
  }, []);

  return (
    <SafeAreaProvider>
      <StatusBar barStyle={isDarkMode ? 'light-content' : 'dark-content'} />
      {/* <AppContent /> */}
      <View>
        <Text>Test</Text>
        <Text>Test</Text>
        <Text>Test</Text>
        <Text>Test</Text>
        <Text>Test</Text>
        <Button title="Vibrate" onPress={onPress} />
        <Button title="Show Toast" onPress={showToast} />
        <Button title="Send SMS" onPress={sendSms} />
        <Button
          onPress={onLaunchCustomScreen}
          title="Launch Custom Activity (Promise)"
          color="#8E44AD" // Purple button
        />
      </View>
      <NativeColorView
        text={message}
        viewColor="#efefef" // Blue color
        style={{
          width: 300,
          height: 100,
          margin: 20,
          justifyContent: 'center',
          alignItems: 'center',
        }}
      />
    </SafeAreaProvider>
  );
}

// function AppContent() {
//   const safeAreaInsets = useSafeAreaInsets();

//   return (
//     <View style={styles.container}>
//       <NewAppScreen
//         templateFileName="App.tsx"
//         safeAreaInsets={safeAreaInsets}
//       />
//     </View>
//   );
// }

// const styles = StyleSheet.create({
//   container: {
//     flex: 1,
//   },
// });

export default App;
