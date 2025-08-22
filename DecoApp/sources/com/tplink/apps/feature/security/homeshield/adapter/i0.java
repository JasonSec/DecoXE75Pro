package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class i0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39158a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39159b;

    public /* synthetic */ i0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39158a = tPThreeLineItemView;
        this.f39159b = context;
    }

    public final Object invoke() {
        return g.s(this.f39158a.getTitle().getText().toString(), this.f39158a.getContent().getText().toString(), this.f39159b.getString(c.f.mp_security_high_risk), this.f39158a.getDetail().getText().toString());
    }
}
