package com.example.prototyp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ChatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.chatactivity)
        val textView = findViewById<TextView>(R.id.textChat)
        textView.text = "Customer1: Hey, I would like to buy the item for €10."

        val buttonEnter = findViewById<Button>(R.id.buttonEnter)
        buttonEnter.setOnClickListener(View.OnClickListener{
            val message = findViewById<EditText>(R.id.editTextMessage).text.toString()
            textView.append("\nMe: $message")
        })
    }
}