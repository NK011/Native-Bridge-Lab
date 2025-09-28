package com.nativebridgelab

import com.facebook.react.ReactPackage
import com.facebook.react.bridge.NativeModule
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.uimanager.ViewManager
import java.util.Collections

// The class implements the ReactPackage interface
class MyReactPackage : ReactPackage {

    // Overridden method to return a list of our custom native modules
    override fun createNativeModules(reactContext: ReactApplicationContext): List<NativeModule> {
        val modules = ArrayList<NativeModule>()
        // 🔑 We add an instance of our module to the list
        modules.add(TriggerVibrationModule(reactContext))
        modules.add(ToastModule(reactContext))
        modules.add(FullSpectrumModule(reactContext))
        modules.add(CustomScreenModule(reactContext)) 
        return modules
    }

    // Overridden method for UI components (no changes needed here)
    override fun createViewManagers(reactContext: ReactApplicationContext): List<ViewManager<*, *>> {
        return listOf(
            ColorViewManager()
        )
    }
}