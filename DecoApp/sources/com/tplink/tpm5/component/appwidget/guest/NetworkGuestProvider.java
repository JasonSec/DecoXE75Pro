package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.i;

public class NetworkGuestProvider extends AppWidgetProvider {
    private void a(Context context) {
        i.b(context, 10000, i.f60153b, NetworkGuestProvider.class, 1000);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        i.a(context, i.f60153b, NetworkGuestProvider.class, 1000);
        i.c(context);
    }

    public void onReceive(Context context, Intent intent) {
        g gVar;
        int i10;
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, NetworkGuestProvider.class)).length <= 0) {
            onDisabled(context);
        } else if ("android.appwidget.action.APPWIDGET_UPDATE".equals(action)) {
            a(context);
            g.b().e(context, 0, Boolean.valueOf(intent.getBooleanExtra("force_fresh", false)), 1);
        } else {
            if (i.f60153b.equals(action)) {
                a(context);
                if (!e.q() && i.u(context)) {
                    gVar = g.b();
                    i10 = 0;
                } else {
                    return;
                }
            } else if (i.f60154c.equals(action)) {
                gVar = g.b();
                i10 = 1;
            } else if (i.f60155d.equals(action)) {
                gVar = g.b();
                i10 = 2;
            } else if (i.f60160i.equals(action)) {
                i.r(context, intent.getExtras());
                return;
            } else {
                return;
            }
            gVar.e(context, i10, Boolean.TRUE, 1);
        }
    }
}
