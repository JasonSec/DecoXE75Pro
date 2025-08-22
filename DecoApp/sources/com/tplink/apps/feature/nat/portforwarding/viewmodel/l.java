package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import ol.a;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortForwardingInfo f32897a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortForwardingViewModel f32898b;

    public /* synthetic */ l(PortForwardingInfo portForwardingInfo, PortForwardingViewModel portForwardingViewModel) {
        this.f32897a = portForwardingInfo;
        this.f32898b = portForwardingViewModel;
    }

    public final void run() {
        PortForwardingViewModel.p(this.f32897a, this.f32898b);
    }
}
