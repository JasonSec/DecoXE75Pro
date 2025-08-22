package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class j8 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessGuestSettingFragment f71410a;

    public /* synthetic */ j8(WirelessGuestSettingFragment wirelessGuestSettingFragment) {
        this.f71410a = wirelessGuestSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71410a.u2(textView, i10, keyEvent);
    }
}
