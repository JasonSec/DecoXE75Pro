package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.View;
import com.tplink.apps.data.iot.client.model.base.IotLockBean;
import v8.n0;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f40483a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f40484b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IotLockBean f40485c;

    public /* synthetic */ u(w wVar, n0 n0Var, IotLockBean iotLockBean) {
        this.f40483a = wVar;
        this.f40484b = n0Var;
        this.f40485c = iotLockBean;
    }

    public final void onClick(View view) {
        this.f40483a.K(this.f40484b, this.f40485c, view);
    }
}
