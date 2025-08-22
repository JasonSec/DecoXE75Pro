package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.DialogInterface;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;

public final /* synthetic */ class o implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationListActivity f42425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutomationTaskBean f42426b;

    public /* synthetic */ o(SmartAutomationListActivity smartAutomationListActivity, AutomationTaskBean automationTaskBean) {
        this.f42425a = smartAutomationListActivity;
        this.f42426b = automationTaskBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f42425a.A2(this.f42426b, dialogInterface, i10);
    }
}
