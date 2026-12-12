package com.rayhan.allinonehub

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val navy = Color.rgb(13, 25, 48)
    private val muted = Color.rgb(174, 188, 211)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = navy
        window.navigationBarColor = Color.rgb(8, 17, 34)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(18))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(13, 25, 48), Color.rgb(24, 43, 76), Color.rgb(12, 28, 52))
            )
        }

        val badge = TextView(this).apply {
            text = "YOUR EVERYDAY APP HUB"
            textSize = 10f
            letterSpacing = 0.16f
            setTextColor(Color.rgb(126, 190, 255))
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            gravity = Gravity.CENTER
            setPadding(dp(13), dp(8), dp(13), dp(8))
            background = rounded(Color.argb(35, 126, 190, 255), dp(30))
        }
        root.addView(badge, centeredWrap())

        val title = TextView(this).apply {
            text = "Everything you need.\\nOne simple hub."
            textSize = 29f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            gravity = Gravity.CENTER
            setLineSpacing(dp(2).toFloat(), 1f)
        }
        val titleParams = centeredWrap().apply {
            topMargin = dp(24)
        }
        root.addView(title, titleParams)

        val subtitle = TextView(this).apply {
            text = "Open Facebook Lite, Atomic Mail and Gmail from one place."
            textSize = 14f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setLineSpacing(dp(3).toFloat(), 1f)
        }
        root.addView(subtitle, centeredWrap().apply {
            topMargin = dp(12)
            leftMargin = dp(8)
            rightMargin = dp(8)
        })

        val cards = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        root.addView(cards, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ).apply {
            topMargin = dp(30)
            bottomMargin = dp(14)
        })

        cards.addView(appCard(
            icon = "f",
            iconBg = Color.rgb(36, 112, 230),
            titleText = "Facebook Lite",
            detail = "Open your Facebook Lite app",
            action = { openApp("com.facebook.lite", "Facebook Lite") }
        ))

        cards.addView(appCard(
            icon = "✉",
            iconBg = Color.rgb(25, 153, 129),
            titleText = "Atomic Mail",
            detail = "Open your private email inbox",
            action = { openApp("com.atomicmail", "Atomic Mail") }
        ))

        cards.addView(appCard(
            icon = "G",
            iconBg = Color.rgb(225, 76, 63),
            titleText = "Gmail / Google Account",
            detail = "Open Gmail and access your Google account",
            action = { openApp("com.google.android.gm", "Gmail") }
        ))

        val note = TextView(this).apply {
            text = "Apps open separately. Install them on your phone for the best experience."
            textSize = 11f
            setTextColor(Color.rgb(157, 174, 198))
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }
        root.addView(note, centeredWrap())

        val footer = TextView(this).apply {
            text = "Developer Rayhan"
            textSize = 11f
            setTextColor(Color.rgb(126, 190, 255))
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            gravity = Gravity.END
            setPadding(0, dp(12), dp(2), 0)
        }
        root.addView(footer, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ))

        setContentView(root)
    }

    private fun appCard(
        icon: String,
        iconBg: Int,
        titleText: String,
        detail: String,
        action: () -> Unit
    ): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(17), dp(14), dp(17))
            background = rounded(Color.rgb(248, 250, 255), dp(20))
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
            elevation = dp(3).toFloat()
        }

        val iconView = TextView(this).apply {
            text = icon
            textSize = if (icon == "✉") 23f else 25f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            gravity = Gravity.CENTER
            background = rounded(iconBg, dp(15))
        }
        card.addView(iconView, LinearLayout.LayoutParams(dp(54), dp(54)))

        val textColumn = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), 0, dp(4), 0)
        }
        val name = TextView(this).apply {
            text = titleText
            textSize = 16f
            setTextColor(Color.rgb(22, 34, 55))
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }
        val description = TextView(this).apply {
            text = detail
            textSize = 12f
            setTextColor(Color.rgb(103, 117, 140))
            setPadding(0, dp(4), 0, 0)
        }
        textColumn.addView(name)
        textColumn.addView(description)
        card.addView(textColumn, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))

        val arrow = TextView(this).apply {
            text = "›"
            textSize = 30f
            setTextColor(Color.rgb(105, 126, 154))
            gravity = Gravity.CENTER
        }
        card.addView(arrow, LinearLayout.LayoutParams(dp(26), dp(42)))

        return card
    }

    private fun openApp(packageName: String, displayName: String) {
        val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
        if (launchIntent != null) {
            try {
                startActivity(launchIntent)
            } catch (_: ActivityNotFoundException) {
                openPlayStore(packageName, displayName)
            }
        } else {
            openPlayStore(packageName, displayName)
        }
    }

    private fun openPlayStore(packageName: String, displayName: String) {
        Toast.makeText(this, "$displayName is not installed. Opening Google Play.", Toast.LENGTH_SHORT).show()
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$packageName")))
        } catch (_: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$packageName")))
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
    }

    private fun centeredWrap(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
