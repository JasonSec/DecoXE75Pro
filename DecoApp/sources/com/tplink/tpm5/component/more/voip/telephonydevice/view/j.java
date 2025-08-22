package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class j implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PinFragment f69112a;

    public /* synthetic */ j(PinFragment pinFragment) {
        this.f69112a = pinFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f69112a.E3(textView, i10, keyEvent);
    }
}
