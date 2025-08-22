package com.tplink.tpm5.component.appwidget.speed;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.i;

public class NetworkSpeedProvider extends AppWidgetProvider {
    private void a(Context context) {
        i.b(context, 10000, i.f60156e, NetworkSpeedProvider.class, 1001);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        g.b().a();
        i.a(context, i.f60156e, NetworkSpeedProvider.class, 1001);
        i.c(context);
    }

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, NetworkSpeedProvider.class)).length <= 0) {
            onDisabled(context);
        } else if ("android.appwidget.action.APPWIDGET_UPDATE".equals(action)) {
            a(context);
            g.b().e(context, (Integer) null, Boolean.valueOf(intent.getBooleanExtra("force_fresh", false)), 0);
        } else if (i.f60156e.equals(action)) {
            a(context);
            if (!e.q() && i.u(context)) {
                g.b().e(context, (Integer) null, Boolean.TRUE, 0);
                g.b().d(context, (Integer) null, (Boolean) null, 0);
            }
        } else if (i.f60160i.equals(action)) {
            i.r(context, intent.getExtras());
        }
    }
}
