package com.yasseraltayah.statuesaver

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Statue Saver - جاهز"
            textSize = 22f
            setPadding(48, 120, 48, 48)
        }
        setContentView(tv)
    }
}
