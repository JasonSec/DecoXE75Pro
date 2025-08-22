package com.tplink.tpm5.component.quicksetup.view.tss.step.network;

import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class i implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f78512a;

    public /* synthetic */ i(TPTwoLineItemView tPTwoLineItemView) {
        this.f78512a = tPTwoLineItemView;
    }

    public final Object invoke() {
        return g.s((String) this.f78512a.getTitle().getText(), (String) this.f78512a.getContent().getText());
    }
}
