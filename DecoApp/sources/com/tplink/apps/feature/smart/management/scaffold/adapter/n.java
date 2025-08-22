package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.View;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import v8.t0;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f40466a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t0 f40467b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IotSwitchBean f40468c;

    public /* synthetic */ n(w wVar, t0 t0Var, IotSwitchBean iotSwitchBean) {
        this.f40466a = wVar;
        this.f40467b = t0Var;
        this.f40468c = iotSwitchBean;
    }

    public final void onClick(View view) {
        this.f40466a.P(this.f40467b, this.f40468c, view);
    }
}
