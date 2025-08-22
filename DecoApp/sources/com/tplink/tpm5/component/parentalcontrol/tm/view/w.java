package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class w implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMProfileSettingFragment f76185a;

    public /* synthetic */ w(ParentControlTMProfileSettingFragment parentControlTMProfileSettingFragment) {
        this.f76185a = parentControlTMProfileSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f76185a.l4(textView, i10, keyEvent);
    }
}
