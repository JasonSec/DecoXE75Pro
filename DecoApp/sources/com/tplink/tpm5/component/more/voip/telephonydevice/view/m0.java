package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class m0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephonyDeviceFragment f69119a;

    public /* synthetic */ m0(TelephonyDeviceFragment telephonyDeviceFragment) {
        this.f69119a = telephonyDeviceFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f69119a.e4(textView, i10, keyEvent);
    }
}
