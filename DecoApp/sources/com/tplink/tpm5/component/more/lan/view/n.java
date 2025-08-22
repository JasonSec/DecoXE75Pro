package com.tplink.tpm5.component.more.lan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class n implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LanIPSettingActivity f63643a;

    public /* synthetic */ n(LanIPSettingActivity lanIPSettingActivity) {
        this.f63643a = lanIPSettingActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f63643a.S2(textView, i10, keyEvent);
    }
}
