package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;
import com.tplink.apps.feature.nat.portforwarding.adapter.PortForwardingDeviceAdapter;
import java.util.List;

public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f32848a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortForwardingAddSheet f32849b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PortForwardingDeviceAdapter f32850c;

    public /* synthetic */ v(List list, PortForwardingAddSheet portForwardingAddSheet, PortForwardingDeviceAdapter portForwardingDeviceAdapter) {
        this.f32848a = list;
        this.f32849b = portForwardingAddSheet;
        this.f32850c = portForwardingDeviceAdapter;
    }

    public final void onClick(View view) {
        PortForwardingAddSheet.B4(this.f32848a, this.f32849b, this.f32850c, view);
    }
}
