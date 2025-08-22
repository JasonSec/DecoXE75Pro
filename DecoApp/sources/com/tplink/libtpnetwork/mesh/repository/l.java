package com.tplink.libtpnetwork.mesh.repository;

import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.SignalLevelListResult;
import ol.g;

public final /* synthetic */ class l implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f56678a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceIdParams f56679b;

    public /* synthetic */ l(c0 c0Var, DeviceIdParams deviceIdParams) {
        this.f56678a = c0Var;
        this.f56679b = deviceIdParams;
    }

    public final void accept(Object obj) {
        this.f56678a.n0(this.f56679b, (SignalLevelListResult) obj);
    }
}
