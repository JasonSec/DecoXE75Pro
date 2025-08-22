package com.tplink.tpm5.component.more.firewall.repository;

import com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f62753a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirewallBean f62754b;

    public /* synthetic */ b(d dVar, FirewallBean firewallBean) {
        this.f62753a = dVar;
        this.f62754b = firewallBean;
    }

    public final Object apply(Object obj) {
        return this.f62753a.k(this.f62754b, (Boolean) obj);
    }
}
