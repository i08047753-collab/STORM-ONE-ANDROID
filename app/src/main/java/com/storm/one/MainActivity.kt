package com.storm.one

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val green = Color.rgb(32, 217, 154)
    private val background = Color.rgb(7, 20, 17)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = background
        window.navigationBarColor = background
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
           setBackgroundColor(this@MainActivity.background)
        }

        val title = TextView(this).apply {
            text = "STORM ONE"
            textSize = 30f
            setTextColor(green)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val face = TextView(this).apply {
            text = "▰       ▰\n\n     ◡"
            textSize = 38f
            setTextColor(green)
            gravity = Gravity.CENTER
        }

        val greeting = TextView(this).apply {
            text = "أهلاً! كيف كان يومك؟"
            textSize = 21f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "أنا هنا عندما تحتاج إلى شيء."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val search = createButton("STORM SEARCH")
        val science = createButton("SCIENTIFIC TOOLS")
        val settings = createButton("SYSTEM")

        search.setOnClickListener {
            Toast.makeText(this, "STORM SEARCH قريباً", Toast.LENGTH_SHORT).show()
        }

        science.setOnClickListener {
            Toast.makeText(this, "الأدوات العلمية قريباً", Toast.LENGTH_SHORT).show()
        }

        settings.setOnClickListener {
            Toast.makeText(this, "إعدادات STORM ONE قريباً", Toast.LENGTH_SHORT).show()
        }

        root.addView(title, margin(100))
        root.addView(face, margin(70))
        root.addView(greeting, margin(25))
        root.addView(description, margin(15))
        root.addView(search, margin(18))
        root.addView(science, margin(18))
        root.addView(settings, margin(18))

        setContentView(root)
    }

    private fun createButton(label: String): TextView {
        return TextView(this).apply {
            text = label
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(green)
            setPadding(20, 18, 20, 18)
            setBackgroundColor(Color.rgb(15, 45, 36))
        }
    }

    private fun margin(bottom: Int): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = bottom
        }
    }
}
