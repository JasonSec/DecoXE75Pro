package com.tplink.tpm5.component.more.report.tm.adapter;

import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.adapter.h;
import gm.a;

public final /* synthetic */ class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f64473a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f64474b;

    public /* synthetic */ g(h.c cVar, int i10) {
        this.f64473a = cVar;
        this.f64474b = i10;
    }

    public final Object invoke() {
        return com.tplink.design.util.accessibility.g.s(this.f64473a.I.b().getContext().getString(R.string.mp_report_ranked_number, new Object[]{Integer.valueOf(this.f64474b + 1)}), this.f64473a.I.f86436e.getText().toString());
    }
}
