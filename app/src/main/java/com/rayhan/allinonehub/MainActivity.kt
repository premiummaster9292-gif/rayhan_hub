package com.rayhan.allinonehub

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebSettings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

private val webViews = mutableListOf<WebView>()

private val bg = Color.rgb(12, 20, 36)
private val panelBg = Color.rgb(25, 39, 62)

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    window.statusBarColor = bg
    window.navigationBarColor = bg

    CookieManager.getInstance().setAcceptCookie(true)

    val root = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(10), dp(12), dp(10), dp(8))
        setBackgroundColor(bg)
    }

    val title = TextView(this).apply {
        text = "RAYHAN HUB"
        textSize = 23f
        setTextColor(Color.WHITE)
        typeface = Typeface.DEFAULT_BOLD
        gravity = Gravity.CENTER
    }

    root.addView(title)

    val subtitle = TextView(this).apply {
        text = "Two Apps • One Screen"
        textSize = 12f
        setTextColor(Color.LTGRAY)
        gravity = Gravity.CENTER
        setPadding(0, dp(4), 0, dp(12))
    }

    root.addView(subtitle)

    val firstPanel = createPanel("WINDOW 1", "Facebook")

    root.addView(
        firstPanel,
        LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        ).apply {
            bottomMargin = dp(9)
        }
    )

    val secondPanel = createPanel("WINDOW 2", "Atomic Mail")

    root.addView(
        secondPanel,
        LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        )
    )

    setContentView(root)
}

private fun createPanel(
    heading: String,
    defaultService: String
): LinearLayout {

    val panel = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(8), dp(8), dp(8), dp(8))
        background = rounded(panelBg, 16)
    }

    val label = TextView(this).apply {
        text = heading
        textSize = 12f
        setTextColor(Color.rgb(126, 190, 255))
        typeface = Typeface.DEFAULT_BOLD
        setPadding(dp(4), dp(2), 0, dp(7))
    }

    panel.addView(label)

    val webView = WebView(this)

    webViews.add(webView)

    configureWebView(webView)

    val buttons = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
    }

    addServiceButton(buttons, "Facebook", webView)
    addServiceButton(buttons, "Atomic Mail", webView)
    addServiceButton(buttons, "Gmail", webView)

    panel.addView(
        buttons,
        LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            dp(42)
        ).apply {
            bottomMargin = dp(7)
        }
    )

    panel.addView(
        webView,
        LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        )
    )

    loadService(webView, defaultService)

    return panel
}

private fun addServiceButton(
    row: LinearLayout,
    service: String,
    webView: WebView
) {

    val button = Button(this).apply {
        text = when (service) {
            "Atomic Mail" -> "Atomic"
            else -> service
        }

        textSize = 10f
        isAllCaps = false
        setTextColor(Color.WHITE)
        background = rounded(
            Color.rgb(48, 91, 145),
            10
        )

        setOnClickListener {
            loadService(webView, service)
        }
    }

    row.addView(
        button,
        LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.
