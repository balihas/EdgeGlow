package com.example.pocoedgelight

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.*
import android.view.View
import android.view.animation.LinearInterpolator

class EdgeGlowView(context: Context) : View(context) {

    private var angle = 0f
    private val strokeWidthPx = 24f
    private val cornerRadiusPx = 90f // Adjust to match Spark 40 screen corners

    private val colors = intArrayOf(
        Color.CYAN, Color.MAGENTA, Color.BLUE, Color.CYAN
    )

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = strokeWidthPx
        maskFilter = BlurMaskFilter(18f, BlurMaskFilter.Blur.SOLID)
    }

    private val animator = ValueAnimator.ofFloat(0f, 360f).apply {
        duration = 2000
        repeatCount = ValueAnimator.INFINITE
        interpolator = LinearInterpolator()
        addUpdateListener {
            angle = it.animatedValue as Float
            invalidate()
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        animator.start()
    }

    override fun onDetachedFromWindow() {
        animator.cancel()
        super.onDetachedFromWindow()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val cx = width / 2f
        val cy = height / 2f

        val shader = SweepGradient(cx, cy, colors, null)
        val matrix = Matrix()
        matrix.postRotate(angle, cx, cy)
        shader.setLocalMatrix(matrix)
        paint.shader = shader

        val halfStroke = strokeWidthPx / 2f
        val rect = RectF(
            halfStroke,
            halfStroke,
            width - halfStroke,
            height - halfStroke
        )
        canvas.drawRoundRect(rect, cornerRadiusPx, cornerRadiusPx, paint)
    }
}
