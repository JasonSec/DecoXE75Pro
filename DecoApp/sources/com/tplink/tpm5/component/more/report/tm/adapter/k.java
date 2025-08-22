package com.tplink.tpm5.component.more.report.tm.adapter;

import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f64488a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f64489b;

    public /* synthetic */ k(String str, e eVar) {
        this.f64488a = str;
        this.f64489b = eVar;
    }

    public final Object invoke() {
        return g.s(this.f64488a, this.f64489b.T().getLabel().getText().toString(), this.f64489b.T().getContext().getString(R.string.easy_mesh_device_mac, new Object[]{this.f64489b.T().getContent().getText().toString().replace("-", "")}));
    }
}
