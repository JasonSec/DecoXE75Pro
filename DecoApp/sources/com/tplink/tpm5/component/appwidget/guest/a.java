package com.tplink.tpm5.component.appwidget.guest;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity;

public class a extends com.tplink.tpm5.component.appwidget.a<l> {

    /* renamed from: g  reason: collision with root package name */
    public static final int f60119g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f60120h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f60121i = 2;

    /* renamed from: f  reason: collision with root package name */
    private final int f60122f;

    public a(Context context, int i10) {
        super(context);
        this.f60122f = i10;
    }

    public a(Context context, int i10, boolean z10) {
        super(context);
        this.f60122f = i10;
        this.f60098e = z10;
    }

    /* access modifiers changed from: protected */
    public void a() {
        ((l) this.f60097d).O();
        i.a(this.f60094a, i.f60153b, NetworkGuestProvider.class, 1000);
    }

    /* access modifiers changed from: protected */
    public PendingIntent b() {
        return i.i(this.f60094a, i.f60168q, WirelessGuestHomeActivity.class, c(), (Bundle) null, true);
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return NetworkGuestProvider.class;
    }

    /* access modifiers changed from: protected */
    public int d() {
        return R.layout.widget_guest_network;
    }

    /* access modifiers changed from: protected */
    public void h() {
        super.h();
        int i10 = this.f60122f;
        if (i10 == 1) {
            ((l) this.f60097d).y(this.f60095b, this.f60096c);
        } else if (i10 == 2) {
            ((l) this.f60097d).x(this.f60095b, this.f60096c);
        } else {
            ((l) this.f60097d).w(this.f60095b, this.f60096c);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public l f(Context context) {
        return new l(context);
    }
}
