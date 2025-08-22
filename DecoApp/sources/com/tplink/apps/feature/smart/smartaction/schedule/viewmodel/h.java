package com.tplink.apps.feature.smart.smartaction.schedule.viewmodel;

import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import ol.g;

public final /* synthetic */ class h implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientScheduleViewModel f42691a;

    public /* synthetic */ h(SmartClientScheduleViewModel smartClientScheduleViewModel) {
        this.f42691a = smartClientScheduleViewModel;
    }

    public final void accept(Object obj) {
        this.f42691a.T((AutomationTaskBean) obj);
    }
}
