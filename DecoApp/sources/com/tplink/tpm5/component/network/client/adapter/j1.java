package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;

public final /* synthetic */ class j1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientSpeedLimitAdapter f72295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f72296b;

    public /* synthetic */ j1(ClientSpeedLimitAdapter clientSpeedLimitAdapter, NetworkDeviceBean networkDeviceBean) {
        this.f72295a = clientSpeedLimitAdapter;
        this.f72296b = networkDeviceBean;
    }

    public final void onClick(View view) {
        this.f72295a.k(this.f72296b, view);
    }
}
