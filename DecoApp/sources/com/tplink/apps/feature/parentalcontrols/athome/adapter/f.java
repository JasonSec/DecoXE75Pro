package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f35796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f35797b;

    public /* synthetic */ f(e eVar, CategoryAndAppBean categoryAndAppBean) {
        this.f35796a = eVar;
        this.f35797b = categoryAndAppBean;
    }

    public final Object invoke() {
        return g.s(this.f35796a.T().getTitle().getText().toString().replaceAll("\\(.*?\\)", ""), this.f35796a.T().getContext().getString(c.h.mp_hs_parent_control_apps_in_total, new Object[]{Integer.valueOf(this.f35797b.getAppIdList().size())}), this.f35796a.T().getContent().getText().toString());
    }
}
