package com.yapperai.android

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 15, 22)
    private val card = Color.rgb(27, 30, 42)
    private val accent = Color.rgb(155, 105, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 55, 24, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "YAPPER AI"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your Minecraft chat comeback assistant"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "● APP READY"
            textSize = 16f
            setTextColor(Color.GREEN)
            setPadding(0, 35, 0, 25)
            gravity = Gravity.CENTER
        }

        val info = TextView(this).apply {
            text = "Waiting for Minecraft connection...\\n\\nYour AI comeback suggestions will appear here."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(20, 35, 20, 35)
            setBackgroundColor(card)
        }

        val connect = Button(this).apply {
            text = "CONNECT TO MINECRAFT"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Minecraft connection will be added next.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val settings = Button(this).apply {
            text = "SETTINGS"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Settings will be added next.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)

        root.addView(
            info,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                220
            )
        )

        root.addView(connect)
        root.addView(settings)

        setContentView(root)
    }
}
