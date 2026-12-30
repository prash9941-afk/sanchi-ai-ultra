package com.sanchi.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(8, 12, 25))

        val title = TextView(this)
        title.text = "SANCHI AI ULTRA"
        title.textSize = 28f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Your Personal AI Assistant"
        subtitle.setTextColor(Color.WHITE)
        subtitle.textSize = 16f
        subtitle.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "Ask me anything..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)

        val button = Button(this)
        button.text = "ACTIVATE SANCHI"

        val answer = TextView(this)
        answer.setTextColor(Color.WHITE)
        answer.textSize = 16f
        answer.gravity = Gravity.CENTER

        button.setOnClickListener {
            answer.text = "Hello! I am SANCHI AI. How can I help you?"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(input)
        layout.addView(button)
        layout.addView(answer)

        setContentView(layout)
    }
}
