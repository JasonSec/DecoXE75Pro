package com.tplink.tpm5.component.network.device.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class w2 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceLocationCustomFragment f73714a;

    public /* synthetic */ w2(DeviceLocationCustomFragment deviceLocationCustomFragment) {
        this.f73714a = deviceLocationCustomFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f73714a.R2(textView, i10, keyEvent);
    }
}
