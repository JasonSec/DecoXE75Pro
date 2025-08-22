package com.tplink.tpm5.component.quicksetup.repository;

import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import ol.o;

public final /* synthetic */ class k implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QuickSetupManager f76501a;

    public /* synthetic */ k(QuickSetupManager quickSetupManager) {
        this.f76501a = quickSetupManager;
    }

    public final Object apply(Object obj) {
        return this.f76501a.c3((TDPMeshDevice) obj);
    }
}
