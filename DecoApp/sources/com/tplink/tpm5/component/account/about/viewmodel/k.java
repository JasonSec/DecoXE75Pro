package com.tplink.tpm5.component.account.about.viewmodel;

import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class k implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f58264a;

    public /* synthetic */ k(SingleLiveEvent2 singleLiveEvent2) {
        this.f58264a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f58264a.n((Integer) obj);
    }
}
