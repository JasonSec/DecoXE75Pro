package com.tplink.apps.feature.report.adapter;

import com.tplink.apps.feature.report.adapter.m;
import com.tplink.apps.feature.report.c;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.c f38796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f38797b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38798c;

    public /* synthetic */ l(m.c cVar, int i10, String str) {
        this.f38796a = cVar;
        this.f38797b = i10;
        this.f38798c = str;
    }

    public final Object invoke() {
        return g.s(this.f38796a.I.b().getContext().getString(c.h.mp_report_ranked_number, new Object[]{Integer.valueOf(this.f38797b + 1)}), this.f38796a.I.f48718h.getText().toString(), this.f38798c);
    }
}
