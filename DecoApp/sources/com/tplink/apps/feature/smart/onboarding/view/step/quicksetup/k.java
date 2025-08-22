package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class k implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IoTDeviceNameSettingFragment f41508a;

    public /* synthetic */ k(IoTDeviceNameSettingFragment ioTDeviceNameSettingFragment) {
        this.f41508a = ioTDeviceNameSettingFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f41508a.D1(textView, i10, keyEvent);
    }
}
