package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class s implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f36017a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CategoryAndAppBean f36018b;

    public /* synthetic */ s(e eVar, CategoryAndAppBean categoryAndAppBean) {
        this.f36017a = eVar;
        this.f36018b = categoryAndAppBean;
    }

    public final Object invoke() {
        return g.s(this.f36017a.T().getTitle().getText().toString().replaceAll("\\(.*?\\)", ""), this.f36017a.T().getContext().getString(c.h.mp_hs_parent_control_apps_in_total, new Object[]{Integer.valueOf(this.f36018b.getAppIdList().size())}), this.f36017a.T().getContent().getText().toString());
    }
}
