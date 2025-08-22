package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import ol.r;

public final /* synthetic */ class j implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f56209a;

    public /* synthetic */ j(Class cls) {
        this.f56209a = cls;
    }

    public final boolean test(Object obj) {
        return this.f56209a.isInstance((TDPGenericDevice) obj);
    }
}
