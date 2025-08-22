package com.tplink.tpm5.component.quicksetup.viewmodel.common;

import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult;
import ol.g;

public final /* synthetic */ class s0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent f78711a;

    public /* synthetic */ s0(SingleLiveEvent singleLiveEvent) {
        this.f78711a = singleLiveEvent;
    }

    public final void accept(Object obj) {
        this.f78711a.n((QsTssSyncResult) obj);
    }
}
