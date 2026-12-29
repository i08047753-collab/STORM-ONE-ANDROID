
package com.storm.one

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.*
import android.view.*
import android.widget.*
import android.graphics.drawable.GradientDrawable
import kotlin.math.*

class MainActivity : Activity() {

    private val green = Color.rgb(32, 217, 154)
    private val dark = Color.rgb(5, 19, 16)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = dark
        window.navigationBarColor = dark

        val root = FrameLayout(this)
        root.setBackgroundColor(dark)

        val scene = CommandRoom(this)
        root.addView(scene, FrameLayout.LayoutParams(-1, -1))

        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(22, 18, 22, 18)
        }

        val g9 = G9Face(this)
        panel.addView(g9, LinearLayout.LayoutParams(125, 85))

        val title = TextView(this).apply {
            text = "STORM ONE"
            textColor = green
            textSize = 25f
            gravity = Gravity.CENTER
            letterSpacing = 0.16f
        }
        panel.addView(title)

        val subtitle = TextView(this).apply {
            text = "COMMAND CENTER"
            textColor = Color.LTGRAY
            textSize = 10f
            gravity = Gravity.CENTER
            letterSpacing = 0.2f
        }
        panel.addView(subtitle)

        val search = EditText(this).apply {
            hint = "Search apps or the web..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            singleLine = true
            setPadding(18, 12, 18, 12)
            background = rounded(0xCC102C24.toInt(), 24)
        }

        val searchParams = LinearLayout.LayoutParams(-1, 54)
        searchParams.setMargins(0, 28, 0, 15)
        panel.addView(search, searchParams)

        search.setOnEditorActionListener { _, _, _ ->
            val query = search.text.toString().trim()
            if (query.isNotEmpty()) {
                openWeb(query)
            }
            true
        }

        val appsButton = makeButton("APPS  ◀")
        panel.addView(appsButton, buttonParams())

        val browserButton = makeButton("STORM BROWSER")
        panel.addView(browserButton, buttonParams())

        val toolsButton = makeButton("SCIENTIFIC TOOLS")
        panel.addView(toolsButton, buttonParams())

        val systemButton = makeButton("SYSTEM STATUS")
        panel.addView(systemButton, buttonParams())

        browserButton.setOnClickListener {
            openWeb("https://www.google.com")
        }

        appsButton.setOnClickListener {
            showApps()
        }

        toolsButton.setOnClickListener {
            showMessage("Scientific tools are being prepared.")
        }

        systemButton.setOnClickListener {
            showMessage(
                "STORM ONE\nAndroid ${android.os.Build.VERSION.RELEASE}"
            )
        }

        val center = FrameLayout.LayoutParams(
            -1, -2, Gravity.CENTER
        ).apply {
            leftMargin = 24
            rightMargin = 24
        }

        root.addView(panel, center)

        var startX = 0f
        root.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = event.x
                    true
                }
                MotionEvent.ACTION_UP -> {
                    if (startX < 45 && event.x - startX > 90) {
                        showApps()
                    }
                    true
                }
                else -> false
            }
        }

        setContentView(root)
    }

    private fun makeButton(label: String): TextView {
        return TextView(this).apply {
            text = label
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            letterSpacing = 0.08f
            background = rounded(0xDD12372C.toInt(), 16)
            isClickable = true
            isFocusable = true
        }
    }

    private fun buttonParams(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(-1, 48).apply {
            setMargins(0, 7, 0, 7)
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            setStroke(1, 0x7730DFA5)
        }
    }

    private fun openWeb(query: String) {
        val url = if (query.startsWith("http")) {
            query
        } else {
            "https://www.google.com/search?q=" +
                Uri.encode(query)
        }

        try {
            startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(url))
            )
        } catch (_: Exception) {
            showMessage("No browser available.")
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun showApps() {
        val apps = packageManager.queryIntentActivities(
            Intent(Intent.ACTION_MAIN).addCategory(
                Intent.CATEGORY_LAUNCHER
            ), 0
        ).sortedBy { it.loadLabel(packageManager).toString() }

        val names = apps.map {
            it.loadLabel(packageManager).toString()
        }.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("STORM APPLICATIONS")
            .setItems(names) { _, index ->
                val intent = packageManager.getLaunchIntentForPackage(
                    apps[index].activityInfo.packageName
                )
                if (intent != null) startActivity(intent)
            }
            .setNegativeButton("CLOSE", null)
            .show()
    }

    private class G9Face(context: android.content.Context) :
        View(context) {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            val cx = width / 2f
            val cy = height / 2f

            paint.color = Color.rgb(24, 65, 52)
            canvas.drawRoundRect(
                cx - 58, cy - 34, cx + 58, cy + 34,
                25f, 25f, paint
            )

            paint.color = Color.rgb(32, 230, 160)
            canvas.drawRoundRect(
                cx - 39, cy - 15, cx - 9, cy + 7,
                9f, 9f, paint
            )
            canvas.drawRoundRect(
                cx + 9, cy - 15, cx + 39, cy + 7,
                9f, 9f, paint
            )

            paint.style = Paint.Style.STROKE
            paint.strokeWidth = 3.5f
            canvas.drawArc(
                cx - 13, cy + 1, cx + 13, cy + 22,
                15f, 150f, false, paint
            )
            paint.style = Paint.Style.FILL
        }
    }

    private class CommandRoom(context: android.content.Context) :
        View(context) {

        private val p = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            val w = width.toFloat()
            val h = height.toFloat()

            p.shader = LinearGradient(
                0f, 0f, w, h,
                intArrayOf(
                    Color.rgb(5, 25, 20),
                    Color.rgb(8, 43, 33),
                    Color.rgb(3, 15, 14)
                ),
                null,
                Shader.TileMode.CLAMP
            )
            canvas.drawRect(0f, 0f, w, h, p)
            p.shader = null

            val path = Path().apply {
                moveTo(0f, h * 0.16f)
                lineTo(w * 0.5f, h * 0.04f)
                lineTo(w, h * 0.16f)
                lineTo(w, h * 0.72f)
                lineTo(w * 0.5f, h * 0.86f)
                lineTo(0f, h * 0.72f)
                close()
            }

            p.color = 0x221FE0A0
            canvas.drawPath(path, p)

            p.color = 0x5530DFA5
            p.style = Paint.Style.STROKE
            p.strokeWidth = 1.5f
            canvas.drawPath(path, p)
            p.style = Paint.Style.FILL

            for (i in 0..5) {
                val y = h * (0.2f + i * 0.1f)
                p.color = 0x2230DFA5
                canvas.drawLine(0f, y, w, y, p)
            }

            drawScreen(canvas, w * 0.08f, h * 0.12f,
                w * 0.32f, h * 0.24f)
            drawScreen(canvas, w * 0.68f, h * 0.12f,
                w * 0.92f, h * 0.24f)
            drawScreen(canvas, w * 0.08f, h * 0.75f,
                w * 0.32f, h * 0.87f)
            drawScreen(canvas, w * 0.68f, h * 0.75f,
                w * 0.92f, h * 0.87f)

            p.color = 0x4430DFA5
            canvas.drawCircle(
                w / 2, h * 0.12f, w * 0.19f, p
            )

            p.color = 0x7730DFA5
            p.style = Paint.Style.STROKE
            p.strokeWidth = 1.5f
            canvas.drawCircle(
                w / 2, h * 0.12f, w * 0.19f, p
            )
            canvas.drawCircle(
                w / 2, h * 0.12f, w * 0.14f, p
            )
            p.style = Paint.Style.FILL
        }

        private fun drawScreen(
            canvas: Canvas,
            l: Float, t: Float, r: Float, b: Float
        ) {
            p.color = 0xAA09251D.toInt()
            canvas.drawRoundRect(
                l, t, r, b, 12f, 12f, p
            )

            p.color = 0x7730DFA5
            p.style = Paint.Style.STROKE
            p.strokeWidth = 1f
            canvas.drawRoundRect(
                l, t, r, b, 12f, 12f, p
            )
            p.style = Paint.Style.FILL
        }
    }
}
