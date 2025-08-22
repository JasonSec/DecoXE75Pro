package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class l0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39167a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39168b;

    public /* synthetic */ l0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39167a = tPThreeLineItemView;
        this.f39168b = context;
    }

    public final Object invoke() {
        return g.s(this.f39167a.getTitle().getText().toString(), this.f39168b.getString(c.f.mp_security_detecting));
    }
}
