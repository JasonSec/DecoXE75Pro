package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import ol.o;

public final /* synthetic */ class q3 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b4 f73115a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f73116b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SpeedLimitInfoBean f73117c;

    public /* synthetic */ q3(b4 b4Var, NetworkDeviceBean networkDeviceBean, SpeedLimitInfoBean speedLimitInfoBean) {
        this.f73115a = b4Var;
        this.f73116b = networkDeviceBean;
        this.f73117c = speedLimitInfoBean;
    }

    public final Object apply(Object obj) {
        return this.f73115a.v(this.f73116b, this.f73117c, (Boolean) obj);
    }
}
