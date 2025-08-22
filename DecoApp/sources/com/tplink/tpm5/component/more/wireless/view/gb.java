package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class gb implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessMloSettingHomeActivity f71355a;

    public /* synthetic */ gb(WirelessMloSettingHomeActivity wirelessMloSettingHomeActivity) {
        this.f71355a = wirelessMloSettingHomeActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71355a.d3(textView, i10, keyEvent);
    }
}
