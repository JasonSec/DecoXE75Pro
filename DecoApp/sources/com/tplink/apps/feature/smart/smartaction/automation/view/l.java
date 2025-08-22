package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;

public final /* synthetic */ class l implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationListActivity f42417a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutomationTaskBean f42418b;

    public /* synthetic */ l(SmartAutomationListActivity smartAutomationListActivity, AutomationTaskBean automationTaskBean) {
        this.f42417a = smartAutomationListActivity;
        this.f42418b = automationTaskBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f42417a.B2(this.f42418b, adapterView, view, i10, j10);
    }
}
