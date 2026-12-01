package com.martin.keyboard

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.view.MotionEvent
import android.view.View
import kotlin.math.max

class MartinKeyboardView(
    context: Context,
    private val onKey: (String) -> Unit
) : View(context) {
    private val density = resources.displayMetrics.density
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val keys = mutableListOf<Pair<RectF, String>>()
    private val bg = 0xFFE7E9ED.toInt()
    private val keyColor = 0xFFFFFFFF.toInt()
    private val specialColor = 0xFFD0D5DD.toInt()
    private val ink = 0xFF20242A.toInt()
    private var downKey: String? = null

    private fun dp(v: Float) = v * density

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val w = MeasureSpec.getSize(widthMeasureSpec)
        setMeasuredDimension(w, dp(258f).toInt())
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(bg)
        keys.clear()
        val w = width.toFloat()
        val gap = dp(4f)
        val side = dp(4f)
        var y = dp(5f)

        // Compact prediction/toolbar strip; controls are visual placeholders in this first build.
        drawKey(canvas, side, y, w - side, y + dp(34f), "⋯   Clipboard      GIF      ⚙", true, false)
        y += dp(40f)

        val rows = listOf(
            listOf("q","w","e","r","t","y","u","i","o","p"),
            listOf("a","s","d","f","g","h","j","k","l"),
            listOf("⇧","z","x","c","v","b","n","m","⌫")
        )
        val rowHeights = dp(43f)
        rows.forEachIndexed { index, row ->
            val rowY = y + index * (rowHeights + gap)
            val usable = w - 2 * side
            val special = if (index == 2) dp(43f) else 0f
            val letterWidth = (usable - gap * (row.size - 1) - special) / (if (index == 2) 7f else row.size.toFloat())
            var x = side
            row.forEach { label ->
                val isSpecial = label == "⇧" || label == "⌫"
                val kw = if (isSpecial) special else letterWidth
                drawKey(canvas, x, rowY, x + kw, rowY + rowHeights, label, isSpecial, false)
                x += kw + gap
            }
        }

        // Bottom row: deliberately generous spacebar while preserving the same total keyboard footprint.
        val bottomY = y + 3 * (rowHeights + gap)
        val h = dp(43f)
        val items = listOf(
            Triple(",", dp(42f), true),
            Triple("☺", dp(42f), true),
            Triple("space", 0f, false),
            Triple(".", dp(42f), true),
            Triple("↵", dp(48f), true)
        )
        val fixed = items.filter { it.second > 0 }.sumOf { it.second.toDouble() }.toFloat()
        val gaps = gap * (items.size - 1)
        val spaceW = max(dp(95f), w - 2 * side - fixed - gaps)
        var x = side
        items.forEach { (label, widthHint, special) ->
            val kw = if (label == "space") spaceW else widthHint
            drawKey(canvas, x, bottomY, x + kw, bottomY + h, if (label == "space") "" else label,
                special, label == "space")
            if (label == "space") keys.add(RectF(x, bottomY - dp(5f), x + kw, bottomY + h) to "space")
            x += kw + gap
        }
    }

    private fun drawKey(c: Canvas, l: Float, t: Float, r: Float, b: Float,
                        label: String, special: Boolean, isSpace: Boolean) {
        val rect = RectF(l, t, r, b)
        paint.color = if (special) specialColor else keyColor
        paint.style = Paint.Style.FILL
        c.drawRoundRect(rect, dp(6f), dp(6f), paint)
        if (!isSpace) {
            paint.color = ink
            paint.textAlign = Paint.Align.CENTER
            paint.textSize = dp(if (label.length > 1) 13f else 19f)
            val baseline = rect.centerY() - (paint.ascent() + paint.descent()) / 2
            c.drawText(label, rect.centerX(), baseline, paint)
        } else {
            paint.color = 0xFF68717D.toInt()
            paint.textAlign = Paint.Align.CENTER
            paint.textSize = dp(12f)
            val baseline = rect.centerY() - (paint.ascent() + paint.descent()) / 2
            c.drawText("English (US)", rect.centerX(), baseline, paint)
        }
        keys.add(rect to label)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                downKey = keys.lastOrNull { it.first.contains(event.x, event.y) }?.second
                return true
            }
            MotionEvent.ACTION_UP -> {
                val hit = keys.lastOrNull { it.first.contains(event.x, event.y) }?.second
                if (hit != null) onKey(hit)
                downKey = null
                return true
            }
            MotionEvent.ACTION_CANCEL -> { downKey = null; return true }
        }
        return true
    }
}
