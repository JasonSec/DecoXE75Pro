package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class zc implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessSettingFragment f71674a;

    public /* synthetic */ zc(WirelessSettingFragment wirelessSettingFragment) {
        this.f71674a = wirelessSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71674a.s2(textView, i10, keyEvent);
    }
}
