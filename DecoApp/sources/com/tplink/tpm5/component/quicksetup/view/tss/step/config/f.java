package com.tplink.tpm5.component.quicksetup.view.tss.step.config;

import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f78439a;

    public /* synthetic */ f(TPTwoLineItemView tPTwoLineItemView) {
        this.f78439a = tPTwoLineItemView;
    }

    public final Object invoke() {
        return g.s((String) this.f78439a.getTitle().getText(), (String) this.f78439a.getContent().getText());
    }
}
