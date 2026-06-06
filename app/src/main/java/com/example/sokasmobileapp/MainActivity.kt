package com.example.sokasmobileapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK
        WindowInsetsControllerCompat(window, window.decorView).apply {
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }
        setContentView(R.layout.activity_main)
        wireDemoClicks()
    }

    private fun wireDemoClicks() {
        bindClick(R.id.headerRow, "Room header")
        bindClick(R.id.viewerPill, "Viewer count")
        bindClick(R.id.seatsRowOne, "Seat")
        bindClick(R.id.seatsRowTwo, "Seat")
        bindClick(R.id.backIcon, "Back")
        bindClick(R.id.atIcon, "Mention")
        bindClick(R.id.personIcon, "User")
        bindClick(R.id.moreIconBottom, "More")
        bindClick(R.id.colorButtons, "Color tool")
        bindClick(R.id.profileAvatarWrap, "Profile avatar")
        bindClick(R.id.nameRow, "Profile info")
        bindClick(R.id.badgeRow, "Badge")
        bindClick(R.id.medalRow, "Medal")
    }

    private fun bindClick(id: Int, label: String) {
        val view = findViewById<View>(id) ?: return
        bindRecursively(view, label)
    }

    private fun bindRecursively(view: View, label: String) {
        view.isClickable = true
        view.isFocusable = true
        view.setOnClickListener {
            Toast.makeText(this, "$label clicked", Toast.LENGTH_SHORT).show()
        }
        if (view is ViewGroup) {
            for (index in 0 until view.childCount) {
                bindRecursively(view.getChildAt(index), label)
            }
        }
    }
}
