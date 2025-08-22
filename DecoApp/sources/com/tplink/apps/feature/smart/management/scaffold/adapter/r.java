package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.View;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import v8.l0;

public final /* synthetic */ class r implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f40475a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l0 f40476b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40477c;

    public /* synthetic */ r(w wVar, l0 l0Var, IotClientBean iotClientBean) {
        this.f40475a = wVar;
        this.f40476b = l0Var;
        this.f40477c = iotClientBean;
    }

    public final void onClick(View view) {
        this.f40475a.I(this.f40476b, this.f40477c, view);
    }
}
