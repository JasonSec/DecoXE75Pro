package com.tplink.tpm5.component.network.device.viewmodel;

import gm.l;
import java.util.function.ToIntFunction;

public final /* synthetic */ class v4 implements ToIntFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f73977a;

    public /* synthetic */ v4(l lVar) {
        this.f73977a = lVar;
    }

    public final int applyAsInt(Object obj) {
        return DeviceTopologyHelper.A(this.f73977a, obj);
    }
}
