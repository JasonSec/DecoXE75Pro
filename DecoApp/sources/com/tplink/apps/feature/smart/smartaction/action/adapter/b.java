package com.tplink.apps.feature.smart.smartaction.action.adapter;

import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f42236a;

    public /* synthetic */ b(TPTwoLineItemView tPTwoLineItemView) {
        this.f42236a = tPTwoLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f42236a.getTitle().getText().toString(), this.f42236a.getContent().getText().toString());
    }
}
