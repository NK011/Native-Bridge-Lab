package com.nativebridgelab

import android.content.Intent
import android.net.Uri
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import com.facebook.react.modules.core.DeviceEventManagerModule

class FullSpectrumModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {
    override fun getName() : String {
        return "FullSpectrumModule"
    }

    // 2. Constants: Expose static data to JS (called once at startup)
    override fun getConstants(): Map<String, Any>? {
        val constants: MutableMap<String, Any> = HashMap()
        // 🔑 CONSTANT: Exposing a static version number
        constants["NATIVE_VERSION"] = "1.0.1_KOTLIN"
        return constants
    }

     // 3. Intents: Launch the native SMS app
    @ReactMethod
    fun launchSmsIntent(phoneNumber: String, message: String) {
        val activity = getCurrentActivity() // Use Activity Context for starting external apps

        if (activity != null) {
            try {
                // 🔑 INTENT: Use Intent.ACTION_SENDTO to launch the SMS composer
                val intent = Intent(Intent.ACTION_SENDTO)
                intent.data = Uri.parse("smsto:$phoneNumber")
                intent.putExtra("sms_body", message)

                // Start the new Activity
                activity.startActivity(intent)

                // Send a Native Event back to JS immediately after launch
                sendEvent("SmsIntentLaunched", "Intent for SMS to $phoneNumber was sent successfully.")

            } catch (e: Exception) {
                sendEvent("SmsIntentLaunchFailed", e.localizedMessage ?: "Failed to launch SMS intent.")
                e.printStackTrace()
            }
        }
    }

    // 4. Helper function to send Native Events back to JavaScript
    private fun sendEvent(eventName: String, message: String) {
        reactApplicationContext
            .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
            .emit(eventName, message)
    }
}