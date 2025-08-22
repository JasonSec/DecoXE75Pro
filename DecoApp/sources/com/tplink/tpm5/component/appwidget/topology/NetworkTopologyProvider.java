package com.tplink.tpm5.component.appwidget.topology;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.i;

public class NetworkTopologyProvider extends AppWidgetProvider {
    private void a(Context context) {
        i.b(context, 10000, i.f60152a, NetworkTopologyProvider.class, 1002);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        i.a(context, i.f60152a, NetworkTopologyProvider.class, 1002);
        i.c(context);
    }

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, NetworkTopologyProvider.class)).length <= 0) {
            onDisabled(context);
        } else if ("android.appwidget.action.APPWIDGET_UPDATE".equals(action)) {
            a(context);
            g.b().e(context, (Integer) null, Boolean.valueOf(intent.getBooleanExtra("force_fresh", false)), 2);
        } else if (i.f60152a.equals(action)) {
            a(context);
            if (!e.q() && i.u(context)) {
                g.b().e(context, (Integer) null, Boolean.TRUE, 2);
            }
        } else if (i.f60160i.equals(action)) {
            i.r(context, intent.getExtras());
        }
    }
}
