package com.nativebridgelab

import android.content.Context
import android.os.Vibrator
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

// The class extends ReactContextBaseJavaModule
class TriggerVibrationModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {

    // Overrides the name property (no 'override fun getName()' needed)
    override fun getName(): String {
        return "TriggerVibration"
    }

    // Exposed method using the @ReactMethod annotation
    @ReactMethod
    fun start() {
        // Kotlin uses 'val' for immutable and 'getSystemService' without explicit cast
        val vibrator = reactApplicationContext.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        
        // Kotlin uses 'if (condition) {}' and safe calls
        vibrator?.vibrate(1000)
    }
}