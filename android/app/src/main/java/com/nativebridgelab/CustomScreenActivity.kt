package com.nativebridgelab

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Note: Using AppCompatActivity is standard practice in modern Android dev
class CustomScreenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 🔑 NOTE: For simplicity, you'll need a basic layout file named 'activity_custom_screen' 
        // in 'android/app/src/main/res/layout/' or you can create views programmatically.
        // Assuming a basic XML layout for standard Android practice:
        setContentView(R.layout.activity_custom_screen) 

        // 1. Receive data passed from the React Native module
        val receivedData = intent.getStringExtra("data_to_pass") ?: "No Data Received"

        val textView = findViewById<TextView>(R.id.textView_data)
        textView.text = "Data from RN: $receivedData"

        // 2. Button to return a result
        val finishButton = findViewById<Button>(R.id.button_finish)
        finishButton.setOnClickListener {
            
            // 3. Prepare the result Intent
            val resultIntent = Intent()
            resultIntent.putExtra("result_message", "Result received from Custom Screen!")
            
            // 4. Set the result code and Intent
            setResult(Activity.RESULT_OK, resultIntent) 
            
            // 5. Close this Activity
            finish() 
        }
    }
}