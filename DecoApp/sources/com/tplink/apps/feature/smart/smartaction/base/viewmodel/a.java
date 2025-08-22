package com.tplink.apps.feature.smart.smartaction.base.viewmodel;

import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import java.util.List;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f42572a;

    public /* synthetic */ a(SingleLiveEvent2 singleLiveEvent2) {
        this.f42572a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f42572a.n((List) obj);
    }
}
