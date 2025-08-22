package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class d0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39139a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39140b;

    public /* synthetic */ d0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39139a = tPThreeLineItemView;
        this.f39140b = context;
    }

    public final Object invoke() {
        return g.s(this.f39139a.getTitle().getText().toString(), this.f39139a.getContent().getText().toString(), this.f39140b.getString(c.f.mp_security_no_risk));
    }
}
