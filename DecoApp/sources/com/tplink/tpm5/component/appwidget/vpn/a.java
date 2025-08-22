package com.tplink.tpm5.component.appwidget.vpn;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;

public class a extends com.tplink.tpm5.component.appwidget.a<j> {

    /* renamed from: g  reason: collision with root package name */
    public static final int f60367g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f60368h = 1;

    /* renamed from: f  reason: collision with root package name */
    private final int f60369f;

    public a(Context context, int i10) {
        super(context);
        this.f60369f = i10;
    }

    public a(Context context, int i10, boolean z10) {
        super(context);
        this.f60369f = i10;
        this.f60098e = z10;
    }

    /* access modifiers changed from: protected */
    public void a() {
        ((j) this.f60097d).F();
        i.a(this.f60094a, i.f60158g, VpnProvider.class, 1005);
    }

    /* access modifiers changed from: protected */
    public PendingIntent b() {
        return i.i(this.f60094a, i.E, VPNClientActivity.class, c(), (Bundle) null, true);
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return VpnProvider.class;
    }

    /* access modifiers changed from: protected */
    public int d() {
        return R.layout.widget_vpn_client;
    }

    /* access modifiers changed from: protected */
    public void h() {
        super.h();
        if (this.f60369f == 1) {
            ((j) this.f60097d).G(this.f60095b, this.f60096c);
        } else {
            ((j) this.f60097d).I(this.f60095b, this.f60096c);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public j f(Context context) {
        return new j(context);
    }
}
