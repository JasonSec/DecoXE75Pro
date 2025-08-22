package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class b0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39130a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39131b;

    public /* synthetic */ b0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39130a = tPThreeLineItemView;
        this.f39131b = context;
    }

    public final Object invoke() {
        return g.s(this.f39130a.getTitle().getText().toString(), this.f39130a.getContent().getText().toString(), this.f39131b.getString(c.f.mp_security_high_risk), this.f39130a.getDetail().getText().toString());
    }
}
