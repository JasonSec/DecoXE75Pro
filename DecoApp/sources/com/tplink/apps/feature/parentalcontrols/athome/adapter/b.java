package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f35720a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f35721b;

    public /* synthetic */ b(TPTwoLineItemView tPTwoLineItemView, CategoryAndAppBean categoryAndAppBean) {
        this.f35720a = tPTwoLineItemView;
        this.f35721b = categoryAndAppBean;
    }

    public final Object invoke() {
        return g.s(this.f35720a.getTitle().getText().toString().replaceAll("\\(.*?\\)", ""), this.f35720a.getContext().getString(c.h.mp_hs_parent_control_apps_in_total, new Object[]{Integer.valueOf(this.f35721b.getAppIdList().size())}), this.f35720a.getContent().getText().toString());
    }
}
