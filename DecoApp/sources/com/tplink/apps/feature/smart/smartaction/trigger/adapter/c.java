package com.tplink.apps.feature.smart.smartaction.trigger.adapter;

import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f42829a;

    public /* synthetic */ c(TPTwoLineItemView tPTwoLineItemView) {
        this.f42829a = tPTwoLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f42829a.getTitle().getText().toString(), this.f42829a.getContent().getText().toString());
    }
}
