package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.DialogInterface;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;

public final /* synthetic */ class v0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartAutomationSettingFragment f42441a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TempSmartBean f42442b;

    public /* synthetic */ v0(SmartAutomationSettingFragment smartAutomationSettingFragment, TempSmartBean tempSmartBean) {
        this.f42441a = smartAutomationSettingFragment;
        this.f42442b = tempSmartBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f42441a.m4(this.f42442b, dialogInterface, i10);
    }
}
