package com.tplink.tpm5.component.network.client.repository;

import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import ol.g;

public final /* synthetic */ class e0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent f72477a;

    public /* synthetic */ e0(SingleLiveEvent singleLiveEvent) {
        this.f72477a = singleLiveEvent;
    }

    public final void accept(Object obj) {
        this.f72477a.n((ClientSpeedBean) obj);
    }
}
