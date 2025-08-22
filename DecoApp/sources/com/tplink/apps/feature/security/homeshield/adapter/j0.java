package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class j0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39161a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39162b;

    public /* synthetic */ j0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39161a = tPThreeLineItemView;
        this.f39162b = context;
    }

    public final Object invoke() {
        return g.s(this.f39161a.getTitle().getText().toString(), this.f39161a.getContent().getText().toString(), this.f39162b.getString(c.f.mp_security_no_risk));
    }
}
