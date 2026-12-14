package com.example.baccarat6analyzer

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }

        val title = TextView(this).apply {
            text = "Baccarat 6 Analyzer"
            textSize = 26f
        }

        val status = TextView(this).apply {
            text = "Тестова версія 0.1"
            textSize = 18f
        }

        val permission = Button(this).apply {
            text = "Надати дозвіл"
            setOnClickListener {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        }

        val start = Button(this).apply {
            text = "Запустити плаваюче вікно"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    startService(
                        Intent(this@MainActivity, OverlayService::class.java)
                    )
                } else {
                    status.text = "Спочатку надайте дозвіл"
                }
            }
        }

        val stop = Button(this).apply {
            text = "Зупинити"
            setOnClickListener {
                stopService(
                    Intent(this@MainActivity, OverlayService::class.java)
                )
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(permission)
        layout.addView(start)
        layout.addView(stop)

        setContentView(layout)
    }
}
