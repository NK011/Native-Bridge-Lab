package com.nativebridgelab

import android.content.Intent // 🔑 Required for Intent
import android.os.Bundle // 🔑 Required for Bundle
import android.util.Log // 🔑 Required for Log
import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint.fabricEnabled
import com.facebook.react.defaults.DefaultReactActivityDelegate
import com.facebook.react.modules.core.DeviceEventManagerModule // 🔑 REQUIRED IMPORT


class MainActivity : ReactActivity() {

  /**
   * Returns the name of the main component registered from JavaScript. This is used to schedule
   * rendering of the component.
   */
  override fun getMainComponentName(): String = "NativeBridgeLab"

  /**
   * Returns the instance of the [ReactActivityDelegate]. We use [DefaultReactActivityDelegate]
   * which allows you to enable New Architecture with a single boolean flags [fabricEnabled]
   */
  override fun createReactActivityDelegate(): ReactActivityDelegate =
      DefaultReactActivityDelegate(this, mainComponentName, fabricEnabled)

  // 🔑 Override this method to handle the incoming Intent data (Deep Link)
  override fun onCreate(savedInstanceState: Bundle?) {
      
      setTheme(R.style.AppTheme) // switch back to app theme
      super.onCreate(savedInstanceState)
      checkIntent(intent) // Check the initial launch intent
  }

    // 🔑 Override this method to handle Intents when the app is already running (e.g., from a web browser)
  override fun onNewIntent(intent: Intent) {
      super.onNewIntent(intent)
      checkIntent(intent) // Check any new intents
  }

// Helper function to log the deep link URI
  private fun checkIntent(intent: Intent?) {
      if (intent != null && intent.action == Intent.ACTION_VIEW) {
          val uri = intent.data
          if (uri != null) {
              // Log the URI so we can confirm the deep link is hitting the native layer
              Log.d("DeepLinkHandler", "Received Deep Link URI: $uri")
              // 2. 🔑 CORE FIX: Pass the Intent to the ReactInstanceManager
              // This static helper method handles passing the URI to the JS Linking module.
              // if (reactInstanceManager != null) {
              //     reactInstanceManager.onNewIntent(intent) 
              // } else {
              //     // Fallback for when the JS bundle hasn't fully loaded yet.
              //     // This scenario is usually handled by react-native-navigation libraries
              //     // or by initializing RN with the intent. Since we are using the 
              //     // onNewIntent hook, the instance manager should handle it for us.
              //     Log.w("DeepLinkHandler", "ReactInstanceManager not available yet.")
              // }
          }
      }
  }

  // 🔑 NEW HOOK: Override the back button press behavior
    override fun onBackPressed() {
        // 1. Get the current React Context (where the JS bridge lives)
        val reactContext = reactInstanceManager.currentReactContext

        if (reactContext != null) {
            // 2. Fire the native event back to JavaScript
          reactContext
              .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
              .emit("hardwareBackPress", null) 

            // IMPORTANT: If you want React Native to handle the event, DO NOT call super.onBackPressed().
            // If you call super, the Activity will finish (the app will close).
            // For back button handling in RN, we usually let RN handle the closure logic in JS.
        } else {
            // If context is null, the app is not fully loaded, so rely on default behavior.
            super.onBackPressed()
        }
    }
}
