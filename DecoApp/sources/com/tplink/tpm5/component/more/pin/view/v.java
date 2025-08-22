package com.tplink.tpm5.component.more.pin.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class v implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PinVerifyFragment f64190a;

    public /* synthetic */ v(PinVerifyFragment pinVerifyFragment) {
        this.f64190a = pinVerifyFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64190a.V3(textView, i10, keyEvent);
    }
}
