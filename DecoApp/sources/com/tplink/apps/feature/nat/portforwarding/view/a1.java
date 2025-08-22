package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;

public final /* synthetic */ class a1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingExternalIpSheet f32794a;

    public /* synthetic */ a1(PortForwardingExternalIpSheet portForwardingExternalIpSheet) {
        this.f32794a = portForwardingExternalIpSheet;
    }

    public final void onFocusChange(View view, boolean z10) {
        PortForwardingExternalIpSheet.L3(this.f32794a, view, z10);
    }
}
