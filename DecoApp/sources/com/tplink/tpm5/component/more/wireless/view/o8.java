package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class o8 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessGuestSettingFragment f71498a;

    public /* synthetic */ o8(WirelessGuestSettingFragment wirelessGuestSettingFragment) {
        this.f71498a = wirelessGuestSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71498a.r2(textView, i10, keyEvent);
    }
}
