package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class ia implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessIoTSettingHomeActivity f71392a;

    public /* synthetic */ ia(WirelessIoTSettingHomeActivity wirelessIoTSettingHomeActivity) {
        this.f71392a = wirelessIoTSettingHomeActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71392a.d3(textView, i10, keyEvent);
    }
}
