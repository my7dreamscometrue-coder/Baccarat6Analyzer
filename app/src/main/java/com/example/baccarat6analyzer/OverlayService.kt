package com.example.baccarat6analyzer

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private var overlay: LinearLayout? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 16, 24, 16)
            setBackgroundColor(Color.parseColor("#DD151515"))
        }

        val title = TextView(this).apply {
            text = "Baccarat 6 Analyzer"
            textSize = 16f
            setTextColor(Color.WHITE)
        }

        val status = TextView(this).apply {
            text = "Тестовий режим"
            setTextColor(Color.GREEN)
        }

        val close = Button(this).apply {
            text = "Закрити"
            setOnClickListener {
                stopSelf()
            }
        }

        panel.addView(title)
        panel.addView(status)
        panel.addView(close)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.END
        params.y = 150

        windowManager.addView(panel, params)
        overlay = panel
    }

    override fun onDestroy() {
        overlay?.let {
            windowManager.removeView(it)
        }
        overlay = null
        super.onDestroy()
    }
}
