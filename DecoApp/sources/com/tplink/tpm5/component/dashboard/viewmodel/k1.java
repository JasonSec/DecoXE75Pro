package com.tplink.tpm5.component.dashboard.viewmodel;

import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class k1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f61004a;

    public /* synthetic */ k1(SingleLiveEvent2 singleLiveEvent2) {
        this.f61004a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f61004a.n((TDPMeshDevice) obj);
    }
}
