package com.rutinadeldia.app;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDate;

/** Widget: la rutina de hoy de la disciplina elegida. */
public class RoutineWidget extends AppWidgetProvider {
    private static final String PICK = "com.rutinadeldia.app.PICK";
    private static final int[] TABS = {R.id.tab0, R.id.tab1, R.id.tab2};

    static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("rutina", Context.MODE_PRIVATE);
    }

    static void refresh(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        m.updateAppWidget(new ComponentName(c, RoutineWidget.class), views(c));
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        refresh(c);
    }

    @Override
    public void onReceive(Context c, Intent i) {
        if (PICK.equals(i.getAction())) prefs(c).edit().putInt("tab", i.getIntExtra("tab", 0)).apply();
        super.onReceive(c, i);
        refresh(c);
    }

    private static RemoteViews views(Context c) {
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
        int tab = prefs(c).getInt("tab", 0);
        String title = c.getString(R.string.app_name), list = c.getString(R.string.open_first);
        try {
            JSONArray day = new JSONObject(prefs(c).getString("plan", "{}")).optJSONArray(LocalDate.now().toString());
            if (day != null) {
                JSONObject r = day.getJSONObject(tab);
                title = r.getString("title");
                list = r.getString("list");
            }
        } catch (JSONException e) {
            // Sin plan legible se muestra la invitación a abrir la app.
        }
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget);
        v.setTextViewText(R.id.title, title);
        v.setTextViewText(R.id.list, list);
        for (int i = 0; i < TABS.length; i++) {
            v.setInt(TABS[i], "setBackgroundResource", i == tab ? R.drawable.tab_on : R.drawable.tab_off);
            v.setTextColor(TABS[i], c.getColor(i == tab ? R.color.white : R.color.plum));
            Intent pick = new Intent(c, RoutineWidget.class).setAction(PICK).putExtra("tab", i);
            v.setOnClickPendingIntent(TABS[i], PendingIntent.getBroadcast(c, i, pick, flags));
        }
        v.setOnClickPendingIntent(R.id.root, PendingIntent.getActivity(c, 9, new Intent(c, MainActivity.class), flags));
        return v;
    }
}
