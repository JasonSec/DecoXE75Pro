package com.tplink.tpm5.component.more.speedtest.viewmodel;

import android.net.Uri;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class n implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f65379a;

    public /* synthetic */ n(SingleLiveEvent2 singleLiveEvent2) {
        this.f65379a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f65379a.n((Uri) obj);
    }
}
