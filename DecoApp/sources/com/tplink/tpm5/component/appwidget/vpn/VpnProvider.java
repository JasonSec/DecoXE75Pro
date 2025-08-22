package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.i;
import sk.c;

public class VpnProvider extends AppWidgetProvider {
    private void a(Context context) {
        i.b(context, 10000, i.f60158g, VpnProvider.class, 1005);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        i.a(context, i.f60158g, VpnProvider.class, 1005);
        i.c(context);
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        c.k().u(a.b.Y0, a.C0470a.f59198q5);
    }

    public void onReceive(Context context, Intent intent) {
        g gVar;
        int i10;
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, VpnProvider.class)).length <= 0) {
            onDisabled(context);
        } else if ("android.appwidget.action.APPWIDGET_UPDATE".equals(action)) {
            a(context);
            g.b().e(context, 0, Boolean.valueOf(intent.getBooleanExtra("force_fresh", false)), 5);
        } else {
            if (i.f60158g.equals(action)) {
                a(context);
                if (!e.q() && i.u(context)) {
                    gVar = g.b();
                    i10 = 0;
                } else {
                    return;
                }
            } else if (i.f60159h.equals(action)) {
                gVar = g.b();
                i10 = 1;
            } else if (i.f60160i.equals(action)) {
                i.r(context, intent.getExtras());
                return;
            } else {
                return;
            }
            gVar.e(context, i10, Boolean.TRUE, 5);
        }
    }
}
