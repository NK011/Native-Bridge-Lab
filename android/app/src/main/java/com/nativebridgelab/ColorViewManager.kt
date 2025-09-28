package com.nativebridgelab

import android.graphics.Color
import android.widget.TextView
import com.facebook.react.uimanager.SimpleViewManager
import com.facebook.react.uimanager.ThemedReactContext
import com.facebook.react.uimanager.annotations.ReactProp

// 1. Extends SimpleViewManager with the native view type (TextView)
class ColorViewManager : SimpleViewManager<TextView>() {

    // 2. Returns the name used to access the component in JavaScript
    override fun getName(): String {
        return "NativeColorView"
    }

    // 3. Creates the actual native view instance
    override fun createViewInstance(reactContext: ThemedReactContext): TextView {
        // Create a simple Android TextView
        val textView = TextView(reactContext)
        textView.text = "Hello from Kotlin ViewManager!"
        return textView
    }

    // 4. Exposes a JavaScript prop named 'color'
    @ReactProp(name = "viewColor")
    fun setViewColor(view: TextView, colorHex: String?) {
        if (colorHex != null) {
            // Set the background color based on the hex string from JS
            view.setBackgroundColor(Color.parseColor(colorHex))
        } else {
            // Default to a light gray if no prop is passed
            view.setBackgroundColor(Color.LTGRAY)
        }
    }

    // 5. Exposes a JavaScript prop named 'text'
    @ReactProp(name = "text")
    fun setText(view: TextView, text: String?) {
        view.text = text ?: "Default Text"
    }
}