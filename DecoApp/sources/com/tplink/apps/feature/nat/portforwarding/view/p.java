package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;
import com.tplink.apps.feature.nat.portforwarding.adapter.e;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class p implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f32833a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortForwardingAddSheet f32834b;

    public /* synthetic */ p(e eVar, PortForwardingAddSheet portForwardingAddSheet) {
        this.f32833a = eVar;
        this.f32834b = portForwardingAddSheet;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        PortForwardingAddSheet.t4(this.f32833a, this.f32834b, tPModalBottomSheet, view);
    }
}
