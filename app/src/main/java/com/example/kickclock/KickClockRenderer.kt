package com.example.kickclock

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import java.util.Calendar
import kotlin.math.min

object KickClockRenderer {

    fun renderClockBitmap(context: Context, sizePx: Int = 512): Bitmap {
        val output = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)

        val cx = sizePx / 2f
        val cy = sizePx / 2f
        val radius = sizePx * 0.44f

        val dialPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#18181B")
            style = Paint.Style.FILL
        }
        canvas.drawCircle(cx, cy, radius, dialPaint)

        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#E11D48")
            style = Paint.Style.STROKE
            strokeWidth = sizePx * 0.02f
        }
        canvas.drawCircle(cx, cy, radius, borderPaint)

        val cal = Calendar.getInstance()
        val hours = cal.get(Calendar.HOUR) % 12
        val minutes = cal.get(Calendar.MINUTE)

        val hourAngle = hours * 30f + minutes * 0.5f
        val minuteAngle = minutes * 6f

        val figureBmp = BitmapFactory.decodeResource(context.resources, R.drawable.figure_cutout)
        val targetScale = (sizePx * 0.35f) / min(figureBmp.width, figureBmp.height).coerceAtLeast(1)

        // Минутная стрелка (условно ноги)
        drawRotatedLayer(canvas, figureBmp, cx, cy, minuteAngle, targetScale, 0.7f, 0.5f)
        // Часовая стрелка (условно голова)
        drawRotatedLayer(canvas, figureBmp, cx, cy, hourAngle, targetScale * 0.75f, 0.5f, 0.8f)

        val pinPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
        canvas.drawCircle(cx, cy, sizePx * 0.03f, pinPaint)

        return output
    }

    private fun drawRotatedLayer(
        canvas: Canvas,
        bitmap: Bitmap,
        pivotX: Float,
        pivotY: Float,
        angleDeg: Float,
        scale: Float,
        anchorRatioX: Float,
        anchorRatioY: Float
    ) {
        val matrix = Matrix().apply {
            postScale(scale, scale)
            postTranslate(
                pivotX - bitmap.width * scale * anchorRatioX,
                pivotY - bitmap.height * scale * anchorRatioY
            )
            postRotate(angleDeg, pivotX, pivotY)
        }
        canvas.drawBitmap(bitmap, matrix, null)
    }
}
