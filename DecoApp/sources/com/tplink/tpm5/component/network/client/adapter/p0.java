package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;

public final /* synthetic */ class p0 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0 f72339a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f72340b;

    public /* synthetic */ p0(y0 y0Var, NetworkDeviceBean networkDeviceBean) {
        this.f72339a = y0Var;
        this.f72340b = networkDeviceBean;
    }

    public final boolean onLongClick(View view) {
        return this.f72339a.B(this.f72340b, view);
    }
}
