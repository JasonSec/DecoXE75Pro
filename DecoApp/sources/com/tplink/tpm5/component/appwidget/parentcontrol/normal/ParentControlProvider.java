package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.persistence.datastore.n;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.i;

public class ParentControlProvider extends AppWidgetProvider {
    private void d(Context context) {
        i.b(context, 10000, i.f60157f, c(), b());
    }

    /* access modifiers changed from: protected */
    public void a(Context context, boolean z10) {
        g.b().e(context, (Integer) null, Boolean.valueOf(z10), 3);
    }

    /* access modifiers changed from: protected */
    public int b() {
        return 1003;
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return ParentControlProvider.class;
    }

    public void onDeleted(Context context, int[] iArr) {
        super.onDeleted(context, iArr);
        c T2 = ((MeshNetworkManager) com.tplink.apps.network.cloud.c.c(AppCloudNetworkService.o()).a(MeshNetworkManager.class)).T2();
        if (T2 != null) {
            n nVar = new n(T2);
            for (int i10 : iArr) {
                nVar.m1(i10, "");
                nVar.X0(i10, Boolean.FALSE);
            }
        }
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        i.a(context, i.f60157f, c(), b());
        i.c(context);
    }

    public void onReceive(Context context, Intent intent) {
        boolean z10;
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, c())).length > 0) {
            if ("android.appwidget.action.APPWIDGET_UPDATE".equals(action)) {
                d(context);
                z10 = intent.getBooleanExtra("force_fresh", false);
            } else if (i.f60157f.equals(action)) {
                d(context);
                if (!e.q()) {
                    z10 = true;
                } else {
                    return;
                }
            } else if (i.f60160i.equals(action)) {
                i.r(context, intent.getExtras());
                return;
            } else {
                return;
            }
            a(context, z10);
            return;
        }
        onDisabled(context);
    }
}
