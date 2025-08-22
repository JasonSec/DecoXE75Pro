package com.tplink.tpm5.component.more.portforwarding.repository;

import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingIdBean;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64230a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortForwardingBean f64231b;

    public /* synthetic */ b(e eVar, PortForwardingBean portForwardingBean) {
        this.f64230a = eVar;
        this.f64231b = portForwardingBean;
    }

    public final Object apply(Object obj) {
        return this.f64230a.p(this.f64231b, (PortForwardingIdBean) obj);
    }
}
