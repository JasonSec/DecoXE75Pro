package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class m1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f35925a;

    public /* synthetic */ m1(TPTwoLineItemView tPTwoLineItemView) {
        this.f35925a = tPTwoLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f35925a.getTitle().getText().toString(), this.f35925a.getContent().getText().toString(), this.f35925a.getTag().getText().toString());
    }
}
