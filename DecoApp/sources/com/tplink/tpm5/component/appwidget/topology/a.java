package com.tplink.tpm5.component.appwidget.topology;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;

public class a extends com.tplink.tpm5.component.appwidget.a<l> {
    public a(Context context) {
        super(context);
    }

    public a(Context context, boolean z10) {
        super(context);
        this.f60098e = z10;
    }

    /* access modifiers changed from: protected */
    public void a() {
        ((l) this.f60097d).J();
        i.a(this.f60094a, i.f60152a, NetworkTopologyProvider.class, 1002);
    }

    /* access modifiers changed from: protected */
    public PendingIntent b() {
        return i.i(this.f60094a, i.f60170s, DeviceListActivity.class, c(), (Bundle) null, true);
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return NetworkTopologyProvider.class;
    }

    /* access modifiers changed from: protected */
    public int d() {
        return R.layout.widget_network_topology;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public l f(Context context) {
        return new l(context);
    }
}
