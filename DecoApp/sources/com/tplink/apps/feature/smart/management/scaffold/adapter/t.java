package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.View;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import v8.l0;

public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f40480a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l0 f40481b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40482c;

    public /* synthetic */ t(w wVar, l0 l0Var, IotClientBean iotClientBean) {
        this.f40480a = wVar;
        this.f40481b = l0Var;
        this.f40482c = iotClientBean;
    }

    public final void onClick(View view) {
        this.f40480a.J(this.f40481b, this.f40482c, view);
    }
}
