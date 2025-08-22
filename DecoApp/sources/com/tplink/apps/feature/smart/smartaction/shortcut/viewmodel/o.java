package com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel;

import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryListBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class o implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f42822a;

    public /* synthetic */ o(SingleLiveEvent2 singleLiveEvent2) {
        this.f42822a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f42822a.n((ShortcutHistoryListBean) obj);
    }
}
