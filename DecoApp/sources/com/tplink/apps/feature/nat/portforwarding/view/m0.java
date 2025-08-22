package com.tplink.apps.feature.nat.portforwarding.view;

import android.view.View;
import com.tplink.apps.feature.nat.portforwarding.adapter.PortForwardingDeviceAdapter;
import java.util.List;

public final /* synthetic */ class m0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f32823a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortForwardingEditActivity f32824b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PortForwardingDeviceAdapter f32825c;

    public /* synthetic */ m0(List list, PortForwardingEditActivity portForwardingEditActivity, PortForwardingDeviceAdapter portForwardingDeviceAdapter) {
        this.f32823a = list;
        this.f32824b = portForwardingEditActivity;
        this.f32825c = portForwardingDeviceAdapter;
    }

    public final void onClick(View view) {
        PortForwardingEditActivity.u3(this.f32823a, this.f32824b, this.f32825c, view);
    }
}
