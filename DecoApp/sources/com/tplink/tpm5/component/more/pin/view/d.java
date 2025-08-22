package com.tplink.tpm5.component.more.pin.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChangePinActivity f64170a;

    public /* synthetic */ d(ChangePinActivity changePinActivity) {
        this.f64170a = changePinActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64170a.K2(textView, i10, keyEvent);
    }
}
