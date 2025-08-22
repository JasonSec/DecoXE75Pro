package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.DialogInterface;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;

public final /* synthetic */ class n0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationSettingFragment f42423a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TempSmartBean f42424b;

    public /* synthetic */ n0(SmartAutomationSettingFragment smartAutomationSettingFragment, TempSmartBean tempSmartBean) {
        this.f42423a = smartAutomationSettingFragment;
        this.f42424b = tempSmartBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f42423a.s4(this.f42424b, dialogInterface, i10);
    }
}
