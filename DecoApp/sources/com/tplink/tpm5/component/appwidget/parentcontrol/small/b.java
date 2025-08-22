package com.tplink.tpm5.component.appwidget.parentcontrol.small;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.parentcontrol.normal.z;
import td.a;

public class b extends z {
    protected b(Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    public String Q(boolean z10, boolean z11, Integer num) {
        if (z10) {
            return this.f60103a.getString(R.string.family_care_owner_blocked);
        }
        if (z11 || num == null || num.intValue() == 0) {
            return this.f60103a.getString(R.string.common_offline);
        }
        if (num.equals(1)) {
            return this.f60103a.getString(R.string.qos_device_connt_unit, new Object[]{num});
        }
        return this.f60103a.getString(R.string.qos_devices_connt_unit, new Object[]{num});
    }

    /* access modifiers changed from: protected */
    public Class<?> W() {
        return ParentControlSmallProvider.class;
    }

    public void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        a.g("ParentControlSmallFreshTask", "*****parent_control-small-fresh*****");
        if (a0()) {
            E0(appWidgetManager, remoteViews);
        } else if (Y()) {
            C0(appWidgetManager, remoteViews);
        } else {
            G0(appWidgetManager, remoteViews);
        }
    }
}
