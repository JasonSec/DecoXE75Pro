package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.content.DialogInterface;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;

public final /* synthetic */ class h0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartShortcutSettingFragment f42773a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TempSmartBean f42774b;

    public /* synthetic */ h0(SmartShortcutSettingFragment smartShortcutSettingFragment, TempSmartBean tempSmartBean) {
        this.f42773a = smartShortcutSettingFragment;
        this.f42774b = tempSmartBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f42773a.Z3(this.f42774b, dialogInterface, i10);
    }
}
