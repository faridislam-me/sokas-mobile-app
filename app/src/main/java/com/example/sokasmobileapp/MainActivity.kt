package com.example.sokasmobileapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop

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
        loadProfilePhoto()
        wireDemoClicks()
    }

    private fun loadProfilePhoto() {
        val avatar = findViewById<ImageView>(R.id.profileAvatarImage) ?: return
        Glide.with(this)
            .load(PROFILE_PHOTO_URL)
            .placeholder(R.drawable.ic_person_placeholder)
            .error(R.drawable.ic_person_placeholder)
            .transform(CircleCrop())
            .into(avatar)
    }

    private fun wireDemoClicks() {
        bindJoinButton()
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

    private fun bindJoinButton() {
        val joinButton = findViewById<TextView>(R.id.joinNowButton) ?: return
        joinButton.isClickable = true
        joinButton.isFocusable = true
        joinButton.setOnClickListener {
            animateClick(joinButton)
            joinButton.text = "Joined"
            joinButton.setBackgroundResource(R.drawable.bg_joined)
            Toast.makeText(this, "Joined successfully", Toast.LENGTH_SHORT).show()
        }
    }

    private fun bindClick(id: Int, label: String) {
        val view = findViewById<View>(id) ?: return
        bindRecursively(view, label)
    }

    private fun bindRecursively(view: View, label: String) {
        if (view.id == R.id.joinNowButton) return
        view.isClickable = true
        view.isFocusable = true
        view.setOnClickListener {
            animateClick(view)
            Toast.makeText(this, "$label clicked", Toast.LENGTH_SHORT).show()
        }
        if (view is ViewGroup) {
            for (index in 0 until view.childCount) {
                bindRecursively(view.getChildAt(index), label)
            }
        }
    }

    private fun animateClick(view: View) {
        view.animate().cancel()
        view.animate()
            .scaleX(0.88f)
            .scaleY(0.88f)
            .alpha(0.78f)
            .setDuration(80)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .alpha(1f)
                    .setDuration(220)
                    .setInterpolator(OvershootInterpolator(2.4f))
                    .start()
            }
            .start()
    }

    companion object {
        private const val PROFILE_PHOTO_URL = "https://randomuser.me/api/portraits/men/75.jpg"
    }
}
