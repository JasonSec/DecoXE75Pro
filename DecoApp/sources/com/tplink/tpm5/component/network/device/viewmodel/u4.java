package com.tplink.tpm5.component.network.device.viewmodel;

import gm.p;
import java.util.Comparator;

public final /* synthetic */ class u4 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f73971a;

    public /* synthetic */ u4(p pVar) {
        this.f73971a = pVar;
    }

    public final int compare(Object obj, Object obj2) {
        return DeviceTopologyHelper.z(this.f73971a, obj, obj2);
    }
}
