package com.tplink.tpm5.component.more.lan.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class y implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubnetMaskSelectActivity f63654a;

    public /* synthetic */ y(SubnetMaskSelectActivity subnetMaskSelectActivity) {
        this.f63654a = subnetMaskSelectActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f63654a.E2(textView, i10, keyEvent);
    }
}
