package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class ib implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessMloSettingHomeActivity f71393a;

    public /* synthetic */ ib(WirelessMloSettingHomeActivity wirelessMloSettingHomeActivity) {
        this.f71393a = wirelessMloSettingHomeActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71393a.f3(textView, i10, keyEvent);
    }
}
