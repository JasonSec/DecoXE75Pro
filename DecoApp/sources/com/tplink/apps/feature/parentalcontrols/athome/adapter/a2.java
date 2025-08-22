package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileInsightWebsitesBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class a2 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileInsightWebsitesBean f35711a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f35712b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f35713c;

    public /* synthetic */ a2(ProfileInsightWebsitesBean profileInsightWebsitesBean, TPTwoLineItemView tPTwoLineItemView, Context context) {
        this.f35711a = profileInsightWebsitesBean;
        this.f35712b = tPTwoLineItemView;
        this.f35713c = context;
    }

    public final Object invoke() {
        return g.s(this.f35711a.getUrl(), this.f35712b.getLabel().getText().toString(), this.f35713c.getString(c.h.mp_hs_parent_control_insights_website_visited_label), this.f35712b.getContent().getText().toString());
    }
}
