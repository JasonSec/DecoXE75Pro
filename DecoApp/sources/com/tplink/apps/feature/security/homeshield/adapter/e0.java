package com.tplink.apps.feature.security.homeshield.adapter;

import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class e0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39142a;

    public /* synthetic */ e0(TPThreeLineItemView tPThreeLineItemView) {
        this.f39142a = tPThreeLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f39142a.getTitle().getText().toString(), this.f39142a.getContent().getText().toString());
    }
}
