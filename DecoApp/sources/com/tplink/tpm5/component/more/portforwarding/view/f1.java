package com.tplink.tpm5.component.more.portforwarding.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class f1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingInternalIpFragment f64327a;

    public /* synthetic */ f1(PortForwardingInternalIpFragment portForwardingInternalIpFragment) {
        this.f64327a = portForwardingInternalIpFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64327a.N1(textView, i10, keyEvent);
    }
}
