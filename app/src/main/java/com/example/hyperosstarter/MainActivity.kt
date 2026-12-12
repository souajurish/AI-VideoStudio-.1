package com.example.hyperosstarter

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/**
 * A safe, standalone HyperOS-inspired demo interface.
 * It only changes this app's own UI; it does not modify Android system settings.
 */
class MainActivity : Activity() {
    private val ink = Color.rgb(27, 31, 43)
    private val muted = Color.rgb(112, 119, 133)
    private val page = Color.rgb(243, 245, 249)
    private val accent = Color.rgb(75, 105, 245)
    private val cardWhite = Color.WHITE
    private val enabledTiles = mutableSetOf("Wi-Fi", "Bluetooth")
    private var currentTab = "Home"
    private lateinit var content: LinearLayout
    private lateinit var root: LinearLayout
    private lateinit var nav: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = page
        window.navigationBarColor = Color.WHITE
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
        buildShell()
        showTab("Home")
    }

    private fun buildShell() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(page)
        }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        }
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(8), dp(8), dp(8))
            setBackgroundColor(Color.WHITE)
            elevation = dp(8).toFloat()
        }
        root.addView(nav, LinearLayout.LayoutParams(-1, dp(66)))
        setContentView(root)
        renderNav()
    }

    private fun showTab(tab: String) {
        currentTab = tab
        content.removeAllViews()
        when (tab) {
            "Home" -> homeScreen()
            "Control" -> controlScreen()
            else -> settingsScreen()
        }
        renderNav()
    }

    private fun renderNav() {
        nav.removeAllViews()
        val tabs = listOf(Triple("⌂", "Home", "Home"), Triple("◉", "Control", "Control"), Triple("⚙", "Settings", "Settings"))
        for ((icon, label, key) in tabs) {
            val selected = currentTab == key
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(12), 0, dp(12), 0)
                setOnClickListener { showTab(key) }
            }
            item.addView(label("$icon", 21f, if (selected) accent else muted, true))
            item.addView(label(label, 11f, if (selected) accent else muted, selected))
            nav.addView(item, LinearLayout.LayoutParams(0, -1, 1f))
        }
    }

    private fun homeScreen() {
        content.addView(header("Good afternoon", "Your phone, your way"))
        val hero = card()
        hero.setBackground(rounded(Color.rgb(54, 79, 190), 28))
        hero.addView(label("SATURDAY  •  DECEMBER 12", 12f, Color.rgb(222, 229, 255), true))
        hero.addView(label("Everything in\none place.", 29f, Color.WHITE, true).apply { setPadding(0, dp(12), 0, dp(8)) })
        hero.addView(label("A clean, calm HyperOS-inspired experience.", 13f, Color.rgb(230, 235, 255), false))
        content.addView(hero, outerParams())

        sectionTitle("Quick access", "Tap a tile to preview its state")
        val tiles = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        addTilePair(tiles, "◉", "Wi-Fi", "Connected", "Bluetooth", "Ready")
        addTilePair(tiles, "☾", "Do Not Disturb", "Off", "✈", "Airplane mode", "Off")
        content.addView(tiles, outerParams())

        sectionTitle("At a glance", "Your everyday essentials")
        val info = card()
        info.addView(label("☀   Weather", 16f, ink, true))
        info.addView(label("24°  ·  Clear skies", 14f, muted, false).apply { setPadding(0, dp(7), 0, 0) })
        info.addView(separator())
        info.addView(label("▣   Device overview", 16f, ink, true))
        info.addView(label("This is a visual demo. No device settings are changed.", 13f, muted, false).apply { setPadding(0, dp(7), 0, 0) })
        content.addView(info, outerParams())
        bottomNote()
    }

    private fun controlScreen() {
        content.addView(header("Control centre", "A simple, familiar quick panel"))
        val clock = card()
        clock.addView(label("12:00", 42f, ink, true))
        clock.addView(label("Saturday, 12 December", 14f, muted, false).apply { setPadding(0, dp(2), 0, 0) })
        content.addView(clock, outerParams())
        sectionTitle("Connectivity", "Demo toggles only — they do not switch system radios")
        val grid = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        addTilePair(grid, "◉", "Wi-Fi", "Connected", "Bluetooth", "Ready")
        addTilePair(grid, "✈", "Airplane mode", "Off", "⌁", "Mobile data", "On")
        addTilePair(grid, "☾", "Do Not Disturb", "Off", "⌁", "Hotspot", "Off")
        content.addView(grid, outerParams())
        sectionTitle("Brightness", "Appearance preview")
        val brightness = card()
        brightness.addView(label("☀   Brightness", 16f, ink, true))
        brightness.addView(label("━━━━━━━━━━━━━━━━", 19f, accent, true).apply { setPadding(0, dp(10), 0, 0) })
        content.addView(brightness, outerParams())
        bottomNote()
    }

    private fun settingsScreen() {
        content.addView(header("Settings", "Make the experience yours"))
        val profile = card()
        profile.addView(label("◉   HyperOS Style", 20f, ink, true))
        profile.addView(label("Interface preview · Version 1.0", 13f, muted, false).apply { setPadding(0, dp(6), 0, 0) })
        content.addView(profile, outerParams())
        sectionTitle("Preferences", "Demo settings inside this app")
        val rows = listOf(
            "▣" to "Display & brightness",
            "▤" to "Wallpaper & personalisation",
            "♫" to "Sound & vibration",
            "♧" to "Notifications",
            "⌕" to "Privacy & safety",
            "ⓘ" to "About this app"
        )
        val panel = card()
        rows.forEachIndexed { index, pair ->
            val line = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(4), dp(13), dp(4), dp(13))
            }
            line.addView(label(pair.first, 21f, accent, true), LinearLayout.LayoutParams(dp(42), -2))
            line.addView(label(pair.second, 15f, ink, false), LinearLayout.LayoutParams(0, -2, 1f))
            line.addView(label("›", 24f, muted, false))
            panel.addView(line)
            if (index != rows.size - 1) panel.addView(separator())
        }
        content.addView(panel, outerParams())
        bottomNote()
    }

    private fun addTilePair(parent: LinearLayout, icon1: String, name1: String, detail1: String,
                            name2: String, detail2: String, detail3: String? = null) {
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row.addView(tile(icon1, name1, detail1), LinearLayout.LayoutParams(0, dp(112), 1f).apply { marginEnd = dp(6) })
        row.addView(tile(if (name2 == "Bluetooth") "ᛒ" else if (name2 == "Airplane mode") "✈" else "◌", name2, detail3 ?: detail2), LinearLayout.LayoutParams(0, dp(112), 1f).apply { marginStart = dp(6) })
        parent.addView(row)
        parent.addView(View(this), LinearLayout.LayoutParams(1, dp(10)))
    }

    private fun tile(icon: String, name: String, detail: String): View {
        val active = enabledTiles.contains(name)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(12), dp(12), dp(12))
            background = rounded(if (active) Color.rgb(225, 232, 255) else Color.WHITE, 22)
            setOnClickListener {
                if (enabledTiles.contains(name)) enabledTiles.remove(name) else enabledTiles.add(name)
                showTab(currentTab)
            }
        }
        box.addView(label(icon, 22f, if (active) accent else ink, true))
        box.addView(label(name, 14f, ink, true).apply { setPadding(0, dp(7), 0, dp(2)) })
        box.addView(label(if (active) "On" else detail, 12f, muted, false))
        return box
    }

    private fun header(title: String, subtitle: String): View {
        val wrap = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(25), dp(22), dp(16))
        }
        wrap.addView(label(title, 29f, ink, true))
        wrap.addView(label(subtitle, 14f, muted, false).apply { setPadding(0, dp(5), 0, 0) })
        return wrap
    }

    private fun sectionTitle(title: String, subtitle: String) {
        val wrap = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(12), dp(22), dp(10))
        }
        wrap.addView(label(title, 18f, ink, true))
        wrap.addView(label(subtitle, 12f, muted, false).apply { setPadding(0, dp(3), 0, 0) })
        content.addView(wrap)
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(18), dp(17), dp(18), dp(17))
        background = rounded(cardWhite, 24)
        elevation = dp(2).toFloat()
    }

    private fun bottomNote() {
        content.addView(label("HyperOS-inspired concept · Independent demo app", 11f, muted, false).apply {
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(14), dp(16), dp(22))
        })
    }

    private fun label(value: String, size: Float, color: Int, bold: Boolean): TextView = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        typeface = if (bold) Typeface.create("sans-serif-medium", Typeface.NORMAL) else Typeface.create("sans-serif", Typeface.NORMAL)
        includeFontPadding = true
    }

    private fun separator(): View = View(this).apply {
        setBackgroundColor(Color.rgb(235, 237, 242))
        layoutParams = LinearLayout.LayoutParams(-1, dp(1)).apply { topMargin = dp(2); bottomMargin = dp(2) }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
    }

    private fun outerParams(): LinearLayout.LayoutParams = LinearLayout.LayoutParams(-1, -2).apply {
        leftMargin = dp(18); rightMargin = dp(18); topMargin = dp(4); bottomMargin = dp(10)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density + 0.5f).toInt()
}
