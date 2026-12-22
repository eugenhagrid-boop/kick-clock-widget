package com.example.kickclock

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews

class KickClockReceiver : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val bitmap = KickClockRenderer.renderClockBitmap(context)
            val views = RemoteViews(context.packageName, R.layout.widget_kick_clock).apply {
                setImageViewBitmap(R.id.clock_image, bitmap)
            }
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
