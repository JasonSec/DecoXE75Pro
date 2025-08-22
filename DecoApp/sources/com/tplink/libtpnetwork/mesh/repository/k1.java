package com.tplink.libtpnetwork.mesh.repository;

import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import ol.g;

public final /* synthetic */ class k1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent f56677a;

    public /* synthetic */ k1(SingleLiveEvent singleLiveEvent) {
        this.f56677a = singleLiveEvent;
    }

    public final void accept(Object obj) {
        this.f56677a.n((TDPMeshDevice) obj);
    }
}
