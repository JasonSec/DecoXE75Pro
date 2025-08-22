package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;

public final /* synthetic */ class o0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0 f72334a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f72335b;

    public /* synthetic */ o0(y0 y0Var, NetworkDeviceBean networkDeviceBean) {
        this.f72334a = y0Var;
        this.f72335b = networkDeviceBean;
    }

    public final void onClick(View view) {
        this.f72334a.A(this.f72335b, view);
    }
}
