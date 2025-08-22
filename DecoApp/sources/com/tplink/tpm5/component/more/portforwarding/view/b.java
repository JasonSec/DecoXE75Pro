package com.tplink.tpm5.component.more.portforwarding.view;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.q0;

public final /* synthetic */ class b implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingActivity f64311a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f64312b;

    public /* synthetic */ b(PortForwardingActivity portForwardingActivity, View view) {
        this.f64311a = portForwardingActivity;
        this.f64312b = view;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f64311a.B2(this.f64312b, menuItem);
    }
}
