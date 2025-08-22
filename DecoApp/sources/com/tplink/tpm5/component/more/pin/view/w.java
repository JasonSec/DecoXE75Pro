package com.tplink.tpm5.component.more.pin.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class w implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PinVerifyFragment f64191a;

    public /* synthetic */ w(PinVerifyFragment pinVerifyFragment) {
        this.f64191a = pinVerifyFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64191a.W3(textView, i10, keyEvent);
    }
}
