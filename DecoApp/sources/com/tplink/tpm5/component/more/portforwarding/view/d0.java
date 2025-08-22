package com.tplink.tpm5.component.more.portforwarding.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class d0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingEditActivity f64319a;

    public /* synthetic */ d0(PortForwardingEditActivity portForwardingEditActivity) {
        this.f64319a = portForwardingEditActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64319a.g3(textView, i10, keyEvent);
    }
}
