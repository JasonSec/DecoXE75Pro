package com.tplink.tpm5.component.more.scaffold.adapter;

import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import gm.a;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MoreFunctionComponent f64735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f64736b;

    public /* synthetic */ b(MoreFunctionComponent moreFunctionComponent, TPTwoLineItemView tPTwoLineItemView) {
        this.f64735a = moreFunctionComponent;
        this.f64736b = tPTwoLineItemView;
    }

    public final Object invoke() {
        return g.s(this.f64735a.getSearchTitle(this.f64736b.getContext()), this.f64735a.getSearchContentDescription(this.f64736b.getContext()));
    }
}
