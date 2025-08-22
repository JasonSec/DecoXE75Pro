package com.tplink.apps.feature.nat.portforwarding.view;

import android.content.DialogInterface;

public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingAddSheet f32836a;

    public /* synthetic */ q(PortForwardingAddSheet portForwardingAddSheet) {
        this.f32836a = portForwardingAddSheet;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        PortForwardingAddSheet.w4(this.f32836a, dialogInterface, i10);
    }
}
