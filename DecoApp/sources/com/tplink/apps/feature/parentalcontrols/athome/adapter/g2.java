package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.i2;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class g2 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f35816a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f35817b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i2.d f35818c;

    public /* synthetic */ g2(Context context, int i10, i2.d dVar) {
        this.f35816a = context;
        this.f35817b = i10;
        this.f35818c = dVar;
    }

    public final Object invoke() {
        return g.s(this.f35816a.getString(c.h.mp_hs_parent_control_insights_ranked_number, new Object[]{String.valueOf(this.f35817b + 1)}), this.f35818c.I.f47395g.getText().toString(), this.f35816a.getString(c.h.mp_hs_parent_control_insights_website_visited_label), this.f35818c.I.f47390b.getText().toString());
    }
}
