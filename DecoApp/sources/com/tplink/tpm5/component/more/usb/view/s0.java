package com.tplink.tpm5.component.more.usb.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class s0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UsbSettingDetailMoreActivity f65741a;

    public /* synthetic */ s0(UsbSettingDetailMoreActivity usbSettingDetailMoreActivity) {
        this.f65741a = usbSettingDetailMoreActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f65741a.w2(textView, i10, keyEvent);
    }
}
