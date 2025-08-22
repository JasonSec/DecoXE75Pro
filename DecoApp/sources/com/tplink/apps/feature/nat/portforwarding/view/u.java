package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class u implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingAddSheet f32845a;

    public /* synthetic */ u(PortForwardingAddSheet portForwardingAddSheet) {
        this.f32845a = portForwardingAddSheet;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return PortForwardingAddSheet.o4(this.f32845a, textView, i10, keyEvent);
    }
}
