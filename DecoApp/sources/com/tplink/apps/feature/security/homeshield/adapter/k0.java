package com.tplink.apps.feature.security.homeshield.adapter;

import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class k0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPThreeLineItemView f39164a;

    public /* synthetic */ k0(TPThreeLineItemView tPThreeLineItemView) {
        this.f39164a = tPThreeLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f39164a.getTitle().getText().toString(), this.f39164a.getContent().getText().toString());
    }
}
