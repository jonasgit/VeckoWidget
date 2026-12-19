package com.mozoft.hellowidget;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import android.widget.RemoteViews;

public class HelloWidget extends AppWidgetProvider {

	private static final String TAG = "VeckonummerWidget";
	
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        final int N = appWidgetIds.length;
		Log.d(TAG, " onUpdate");
		Calendar DateToShow = Calendar.getInstance();
	    DateToShow.setFirstDayOfWeek(Calendar.MONDAY);
	    DateToShow.setMinimalDaysInFirstWeek(4);

        // Perform this loop procedure for each App Widget that belongs to this provider
        for (int i=0; i<N; i++) {
            int appWidgetId = appWidgetIds[i];

            // Get the layout for the App Widget and attach an on-click listener to the button
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.main);
    		views.setTextViewText(R.id.widget_textview_id, "Vecka "
    				+ DateToShow.get(Calendar.WEEK_OF_YEAR));

            // Tell the AppWidgetManager to perform an update on the current App Widget
            appWidgetManager.updateAppWidget(appWidgetId, views);
        }
    }
}

/*	public void onUpdate(Context context, AppWidgetManager appWidgetManager,
			int[] appWidgetIds) {
		Log.d(TAG, " onUpdate");
		Calendar DateToShow = Calendar.getInstance();
	    DateToShow.setFirstDayOfWeek(Calendar.MONDAY);
	    DateToShow.setMinimalDaysInFirstWeek(4);

		RemoteViews remoteViews;
		remoteViews = new RemoteViews(context.getPackageName(),
				R.layout.main);
		remoteViews.setTextViewText(R.id.widget_textview_id, "Vecka "
				+ DateToShow.get(Calendar.WEEK_OF_YEAR));
		appWidgetManager.updateAppWidget(appWidgetManager, remoteViews);

		Log.d(TAG, " "+DateToShow);
	}
	*/
    
/*public class HelloWidget extends AppWidgetProvider {

	private static final String TAG = "VeckonummerWidget";
	Timer timer = null;
	
	public void onUpdate(Context context, AppWidgetManager appWidgetManager,
			int[] appWidgetIds) {
		Log.d(TAG, " onUpdate");
		if (timer != null) {
			timer.cancel();
		}
		Timer timer = new Timer();
		timer.scheduleAtFixedRate(new MyTime(context, appWidgetManager), 1,
			10000);
	}

	public void onDisabled(Context context) {
		Log.d(TAG, " onDisabled");
		if(timer!=null) {
			timer.cancel();
			timer.purge();
		}
		timer = null;
	}

	private class MyTime extends TimerTask {
		RemoteViews remoteViews;
		AppWidgetManager appWidgetManager;
		ComponentName thisWidget;

	    public MyTime(Context context, AppWidgetManager appWidgetManager) {
			this.appWidgetManager = appWidgetManager;
			remoteViews = new RemoteViews(context.getPackageName(),
					R.layout.main);
			thisWidget = new ComponentName(context, HelloWidget.class);

	    }

		public void run() {
			Calendar DateToShow = Calendar.getInstance();
		    DateToShow.setFirstDayOfWeek(Calendar.MONDAY);
		    DateToShow.setMinimalDaysInFirstWeek(4);

			remoteViews.setTextViewText(R.id.widget_textview_id, "Vecka "
					+ DateToShow.get(Calendar.WEEK_OF_YEAR));
			appWidgetManager.updateAppWidget(thisWidget, remoteViews);

			Log.d(TAG, " "+DateToShow);
		}
	}
}
*/