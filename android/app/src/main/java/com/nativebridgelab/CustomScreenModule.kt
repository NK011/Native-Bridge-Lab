package com.nativebridgelab

import android.app.Activity
import android.content.Intent
import com.facebook.react.bridge.BaseActivityEventListener
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

class CustomScreenModule(reactContext: ReactApplicationContext) : 
    ReactContextBaseJavaModule(reactContext) { 

    private var promise: Promise? = null
    private val ACTIVITY_REQUEST_CODE = 100 

    init {
        reactContext.addActivityEventListener(object : BaseActivityEventListener() {
             // 🔑 THE FIX IS HERE: Activity is NON-NULLABLE (no ?)
             override fun onActivityResult(
                activity: Activity, 
                requestCode: Int, 
                resultCode: Int, 
                data: Intent?
            ) {
                if (requestCode == ACTIVITY_REQUEST_CODE) {
                    if (this@CustomScreenModule.promise == null) return

                    if (resultCode == Activity.RESULT_OK) {
                        val resultMessage = data?.getStringExtra("result_message") ?: "Result OK, no message."
                        this@CustomScreenModule.promise?.resolve(resultMessage)
                    } else {
                        this@CustomScreenModule.promise?.reject("ACTIVITY_CANCELED", "Custom screen navigation was canceled.")
                    }
                    this@CustomScreenModule.promise = null
                }
            }
        })
    }
    
    override fun getName(): String {
        return "CustomScreenModule"
    }

    @ReactMethod
    fun navigateToCustomScreen(data: String, promise: Promise) {
        val activity = getCurrentActivity()

        if (activity == null) {
            promise.reject("ACTIVITY_NULL", "Current activity is null.")
            return
        }

        this.promise = promise

        try {
            val intent = Intent(activity, CustomScreenActivity::class.java)
            intent.putExtra("data_to_pass", data)
            activity.startActivityForResult(intent, ACTIVITY_REQUEST_CODE)
        } catch (e: Exception) {
            promise.reject("START_ACTIVITY_ERROR", e.localizedMessage)
        }
    }
}