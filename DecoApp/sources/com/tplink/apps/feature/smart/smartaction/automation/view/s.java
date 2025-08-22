package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;

public final /* synthetic */ class s implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationMainFragment f42434a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutomationTaskBean f42435b;

    public /* synthetic */ s(SmartAutomationMainFragment smartAutomationMainFragment, AutomationTaskBean automationTaskBean) {
        this.f42434a = smartAutomationMainFragment;
        this.f42435b = automationTaskBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f42434a.Z1(this.f42435b, adapterView, view, i10, j10);
    }
}
