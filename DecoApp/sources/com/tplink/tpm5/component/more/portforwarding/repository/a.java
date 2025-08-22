package com.tplink.tpm5.component.more.portforwarding.repository;

import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64228a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortForwardingBean f64229b;

    public /* synthetic */ a(e eVar, PortForwardingBean portForwardingBean) {
        this.f64228a = eVar;
        this.f64229b = portForwardingBean;
    }

    public final Object apply(Object obj) {
        return this.f64228a.s(this.f64229b, (Boolean) obj);
    }
}
