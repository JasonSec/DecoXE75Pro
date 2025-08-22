package com.tplink.tpm5.component.appwidget.parentcontrol.small;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;

public class a extends com.tplink.tpm5.component.appwidget.a<b> {
    protected a(Context context) {
        super(context);
    }

    public a(Context context, boolean z10) {
        super(context);
        this.f60098e = z10;
    }

    /* access modifiers changed from: protected */
    public void a() {
        i.a(this.f60094a, i.f60157f, ParentControlSmallProvider.class, 1004);
    }

    /* access modifiers changed from: protected */
    public PendingIntent b() {
        return i.i(this.f60094a, i.f60172u, MainActivity.class, c(), (Bundle) null, true);
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return ParentControlSmallProvider.class;
    }

    /* access modifiers changed from: protected */
    public int d() {
        return R.layout.widget_parent_control_small;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public b f(Context context) {
        return new b(context);
    }
}
