package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;
import com.tplink.apps.feature.nat.portforwarding.adapter.PortForwardingDeviceAdapter;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.List;

public final /* synthetic */ class c0 implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingDeviceAdapter f32799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f32800b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PortForwardingAddSheet f32801c;

    public /* synthetic */ c0(PortForwardingDeviceAdapter portForwardingDeviceAdapter, List list, PortForwardingAddSheet portForwardingAddSheet) {
        this.f32799a = portForwardingDeviceAdapter;
        this.f32800b = list;
        this.f32801c = portForwardingAddSheet;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        PortForwardingAddSheet.A4(this.f32799a, this.f32800b, this.f32801c, tPModalBottomSheet, view);
    }
}
