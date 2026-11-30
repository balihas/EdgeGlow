package com.example.pocoedgelight

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class EdgeGlowView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    private var glowAlpha = 255
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 28f
        maskFilter = BlurMaskFilter(24f, BlurMaskFilter.Blur.NORMAL)
    }

    init {
        setLayerType(LAYER_TYPE_SOFTWARE, null)
        // Pulse animation mimicking Xiaomi/POCO notification rhythm
        ValueAnimator.ofInt(60, 255, 60).apply {
            duration = 1600
            repeatCount = ValueAnimator.INFINITE
            addUpdateListener {
                glowAlpha = it.animatedValue as Int
                invalidate()
            }
            start()
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val rect = RectF(14f, 14f, width - 14f, height - 14f)
        
        // Xiaomi/POCO style cyan-blue gradient
        paint.shader = LinearGradient(
            0f, 0f, width.toFloat(), height.toFloat(),
            intArrayOf(Color.CYAN, Color.BLUE, Color.MAGENTA, Color.CYAN),
            null, Shader.TileMode.CLAMP
        )
        paint.alpha = glowAlpha
        canvas.drawRoundRect(rect, 65f, 65f, paint)
    }
}
