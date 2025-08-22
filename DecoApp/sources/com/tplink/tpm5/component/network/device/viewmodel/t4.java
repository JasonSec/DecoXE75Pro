package com.tplink.tpm5.component.network.device.viewmodel;

import gm.l;
import java.util.function.Function;

public final /* synthetic */ class t4 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f73962a;

    public /* synthetic */ t4(l lVar) {
        this.f73962a = lVar;
    }

    public final Object apply(Object obj) {
        return DeviceTopologyHelper.y(this.f73962a, obj);
    }
}
