package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class h0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39154a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39155b;

    public /* synthetic */ h0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39154a = tPThreeLineItemView;
        this.f39155b = context;
    }

    public final Object invoke() {
        return g.s(this.f39154a.getTitle().getText().toString(), this.f39155b.getString(c.f.mp_security_detecting));
    }
}
