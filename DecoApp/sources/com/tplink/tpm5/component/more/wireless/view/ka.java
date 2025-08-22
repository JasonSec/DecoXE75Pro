package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class ka implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessIoTSettingHomeActivity f71434a;

    public /* synthetic */ ka(WirelessIoTSettingHomeActivity wirelessIoTSettingHomeActivity) {
        this.f71434a = wirelessIoTSettingHomeActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71434a.f3(textView, i10, keyEvent);
    }
}
