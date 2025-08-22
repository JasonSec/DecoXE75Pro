package com.tplink.apps.feature.smart.smartaction.schedule.viewmodel;

import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientScheduleViewModel f42684a;

    public /* synthetic */ a(SmartClientScheduleViewModel smartClientScheduleViewModel) {
        this.f42684a = smartClientScheduleViewModel;
    }

    public final void accept(Object obj) {
        this.f42684a.V((AutomationListBean) obj);
    }
}
