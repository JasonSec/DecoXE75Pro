package com.tplink.tpm5.component.more.portforwarding.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class p implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingAddFragment f64351a;

    public /* synthetic */ p(PortForwardingAddFragment portForwardingAddFragment) {
        this.f64351a = portForwardingAddFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64351a.g4(textView, i10, keyEvent);
    }
}
