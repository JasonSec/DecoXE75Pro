package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;
import com.tplink.apps.feature.nat.portforwarding.adapter.PortForwardingDeviceAdapter;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.List;

public final /* synthetic */ class n0 implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingDeviceAdapter f32827a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f32828b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PortForwardingEditActivity f32829c;

    public /* synthetic */ n0(PortForwardingDeviceAdapter portForwardingDeviceAdapter, List list, PortForwardingEditActivity portForwardingEditActivity) {
        this.f32827a = portForwardingDeviceAdapter;
        this.f32828b = list;
        this.f32829c = portForwardingEditActivity;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        PortForwardingEditActivity.t3(this.f32827a, this.f32828b, this.f32829c, tPModalBottomSheet, view);
    }
}
