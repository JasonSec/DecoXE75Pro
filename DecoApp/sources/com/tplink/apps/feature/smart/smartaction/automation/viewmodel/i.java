package com.tplink.apps.feature.smart.smartaction.automation.viewmodel;

import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationViewModel f42471a;

    public /* synthetic */ i(SmartAutomationViewModel smartAutomationViewModel) {
        this.f42471a = smartAutomationViewModel;
    }

    public final void accept(Object obj) {
        this.f42471a.X((AutomationTaskBean) obj);
    }
}
