package com.tplink.apps.feature.security.homeshield.adapter;

import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class g0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39150a;

    public /* synthetic */ g0(TPThreeLineItemView tPThreeLineItemView) {
        this.f39150a = tPThreeLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f39150a.getTitle().getText().toString(), this.f39150a.getContent().getText().toString());
    }
}
