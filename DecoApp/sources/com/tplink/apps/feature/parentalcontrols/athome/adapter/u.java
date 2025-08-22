package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class u implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f36046a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f36047b;

    public /* synthetic */ u(TPTwoLineItemView tPTwoLineItemView, CategoryAndAppBean categoryAndAppBean) {
        this.f36046a = tPTwoLineItemView;
        this.f36047b = categoryAndAppBean;
    }

    public final Object invoke() {
        return g.s(this.f36046a.getTitle().getText().toString().replaceAll("\\(.*?\\)", ""), this.f36046a.getContext().getString(c.h.mp_hs_parent_control_apps_in_total, new Object[]{Integer.valueOf(this.f36047b.getAppIdList().size())}), this.f36046a.getContent().getText().toString());
    }
}
