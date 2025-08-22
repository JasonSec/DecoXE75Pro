package com.tplink.apps.feature.security.homeshield.adapter;

import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class f0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39146a;

    public /* synthetic */ f0(TPThreeLineItemView tPThreeLineItemView) {
        this.f39146a = tPThreeLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f39146a.getTitle().getText().toString(), this.f39146a.getContent().getText().toString());
    }
}
