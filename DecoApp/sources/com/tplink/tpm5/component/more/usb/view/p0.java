package com.tplink.tpm5.component.more.usb.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class p0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UsbSettingDetailActivity f65735a;

    public /* synthetic */ p0(UsbSettingDetailActivity usbSettingDetailActivity) {
        this.f65735a = usbSettingDetailActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f65735a.S2(textView, i10, keyEvent);
    }
}
