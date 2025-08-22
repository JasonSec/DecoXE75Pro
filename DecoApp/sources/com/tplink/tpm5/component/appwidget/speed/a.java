package com.tplink.tpm5.component.appwidget.speed;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;

public class a extends com.tplink.tpm5.component.appwidget.a<i> {
    public a(Context context) {
        super(context);
    }

    public a(Context context, boolean z10) {
        super(context);
        this.f60098e = z10;
    }

    /* access modifiers changed from: protected */
    public void a() {
        ((i) this.f60097d).J();
        g.b().a();
        i.a(this.f60094a, i.f60156e, NetworkSpeedProvider.class, 1001);
    }

    /* access modifiers changed from: protected */
    public PendingIntent b() {
        return i.i(this.f60094a, 2000, DeviceListActivity.class, c(), (Bundle) null, true);
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return NetworkSpeedProvider.class;
    }

    /* access modifiers changed from: protected */
    public int d() {
        return R.layout.widget_network_speed;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public i f(Context context) {
        return new i(context);
    }
}
