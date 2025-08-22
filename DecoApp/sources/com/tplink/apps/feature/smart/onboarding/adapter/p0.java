package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.onboarding.bean.IotBrandProfileBean;

public final /* synthetic */ class p0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q0 f40870a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotBrandProfileBean f40871b;

    public /* synthetic */ p0(q0 q0Var, IotBrandProfileBean iotBrandProfileBean) {
        this.f40870a = q0Var;
        this.f40871b = iotBrandProfileBean;
    }

    public final void onClick(View view) {
        this.f40870a.f(this.f40871b, view);
    }
}
