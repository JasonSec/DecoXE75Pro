package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.DialogInterface;
import android.view.KeyEvent;

public final /* synthetic */ class f0 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMProfileSettingFragment f75976a;

    public /* synthetic */ f0(ParentControlTMProfileSettingFragment parentControlTMProfileSettingFragment) {
        this.f75976a = parentControlTMProfileSettingFragment;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return this.f75976a.m4(dialogInterface, i10, keyEvent);
    }
}
