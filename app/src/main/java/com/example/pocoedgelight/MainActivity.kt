package com.example.pocoedgelight

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(64, 128, 64, 64)
        }

        val btnOverlay = Button(this).apply {
            text = "1. Grant Display Over Apps"
            setOnClickListener {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        }

        val btnNotification = Button(this).apply {
            text = "2. Grant Notification Access"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        val btnTest = Button(this).apply {
            text = "3. Test Edge Glow"
            setOnClickListener {
                startActivity(Intent(this@MainActivity, EdgeGlowActivity::class.java))
            }
        }

        layout.addView(btnOverlay)
        layout.addView(btnNotification)
        layout.addView(btnTest)
        setContentView(layout)
    }
}
