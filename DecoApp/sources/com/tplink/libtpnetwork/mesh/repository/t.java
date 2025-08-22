package com.tplink.libtpnetwork.mesh.repository;

import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceTopologyParams;
import ol.o;

public final /* synthetic */ class t implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f56732a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceTopologyParams f56733b;

    public /* synthetic */ t(c0 c0Var, DeviceTopologyParams deviceTopologyParams) {
        this.f56732a = c0Var;
        this.f56733b = deviceTopologyParams;
    }

    public final Object apply(Object obj) {
        return this.f56732a.z0(this.f56733b, (Boolean) obj);
    }
}
