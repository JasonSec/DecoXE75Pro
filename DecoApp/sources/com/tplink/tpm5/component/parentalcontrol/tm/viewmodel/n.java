package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightResult;
import ol.g;

public final /* synthetic */ class n implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f76261a;

    public /* synthetic */ n(SingleLiveEvent2 singleLiveEvent2) {
        this.f76261a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f76261a.n((OwnerObtainInsightResult) obj);
    }
}
