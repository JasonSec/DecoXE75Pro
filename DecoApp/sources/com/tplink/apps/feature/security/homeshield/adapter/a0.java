package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class a0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39124b;

    public /* synthetic */ a0(TPThreeLineItemView tPThreeLineItemView, Context context) {
        this.f39123a = tPThreeLineItemView;
        this.f39124b = context;
    }

    public final Object invoke() {
        return g.s(this.f39123a.getTitle().getText().toString(), this.f39123a.getContent().getText().toString(), this.f39124b.getString(c.f.mp_security_high_risk), this.f39123a.getDetail().getText().toString());
    }
}
