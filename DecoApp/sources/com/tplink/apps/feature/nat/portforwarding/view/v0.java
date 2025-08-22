package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class v0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingEditActivity f32851a;

    public /* synthetic */ v0(PortForwardingEditActivity portForwardingEditActivity) {
        this.f32851a = portForwardingEditActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return PortForwardingEditActivity.h3(this.f32851a, textView, i10, keyEvent);
    }
}
