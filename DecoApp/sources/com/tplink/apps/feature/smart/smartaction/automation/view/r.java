package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.DialogInterface;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;

public final /* synthetic */ class r implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationMainFragment f42431a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutomationTaskBean f42432b;

    public /* synthetic */ r(SmartAutomationMainFragment smartAutomationMainFragment, AutomationTaskBean automationTaskBean) {
        this.f42431a = smartAutomationMainFragment;
        this.f42432b = automationTaskBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f42431a.W1(this.f42432b, dialogInterface, i10);
    }
}
