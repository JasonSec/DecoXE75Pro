package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.content.DialogInterface;
import android.view.KeyEvent;

public final /* synthetic */ class k0 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartShortcutSettingFragment f42779a;

    public /* synthetic */ k0(SmartShortcutSettingFragment smartShortcutSettingFragment) {
        this.f42779a = smartShortcutSettingFragment;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return this.f42779a.X3(dialogInterface, i10, keyEvent);
    }
}
