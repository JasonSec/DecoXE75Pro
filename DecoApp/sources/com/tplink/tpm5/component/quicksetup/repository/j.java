package com.tplink.tpm5.component.quicksetup.repository;

import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import ol.r;

public final /* synthetic */ class j implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f76500a;

    public /* synthetic */ j(String str) {
        this.f76500a = str;
    }

    public final boolean test(Object obj) {
        return QuickSetupManager.b3(this.f76500a, (TDPMeshDevice) obj);
    }
}
