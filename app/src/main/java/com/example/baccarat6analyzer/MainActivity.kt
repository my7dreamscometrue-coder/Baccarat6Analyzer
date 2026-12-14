package com.example.baccarat6analyzer

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this).apply {
            text = "Baccarat 6 Analyzer\n\nДіагностична версія 0.2"
            textSize = 24f
            gravity = Gravity.CENTER
        }

        setContentView(text)
    }
}
