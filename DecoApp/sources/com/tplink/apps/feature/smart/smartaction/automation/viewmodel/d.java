package com.tplink.apps.feature.smart.smartaction.automation.viewmodel;

import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f42466a;

    public /* synthetic */ d(SingleLiveEvent2 singleLiveEvent2) {
        this.f42466a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f42466a.n((AutomationListBean) obj);
    }
}
