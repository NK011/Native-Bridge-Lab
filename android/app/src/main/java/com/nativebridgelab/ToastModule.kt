package com.nativebridgelab

import android.os.Handler
import android.os.Looper
import android.widget.Toast
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

class ToastModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {

    override fun getName(): String {
        return "ToastModule"
    }

    // Expose a method to JavaScript that takes the message and duration
    @ReactMethod
    fun show(message: String, duration: Int) {
        // 🔑 1. Get the current Activity (Screen)
        val activity = getCurrentActivity() 

        // Toast messages MUST run on the main UI thread.
        // We use a Handler connected to the Main Looper to ensure this.
        Handler(Looper.getMainLooper()).post {
            // Check if the Activity is available (i.e., the app is visible)
            if (activity != null) {
                // 🔑 2. Show the Toast using the Activity context
                val toastDuration = if (duration == 1) Toast.LENGTH_LONG else Toast.LENGTH_SHORT

                Toast.makeText(activity, message, toastDuration).show()
            } else {
                // Fallback: If no Activity is active, use the Application Context
                Toast.makeText(reactApplicationContext, "Activity not found: $message", Toast.LENGTH_SHORT).show()
            }
        }
    }
}