package com.tplink.apps.feature.smart.smartaction.automation.viewmodel;

import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f42463a;

    public /* synthetic */ a(SingleLiveEvent2 singleLiveEvent2) {
        this.f42463a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f42463a.n((AutomationHistoryListBean) obj);
    }
}
