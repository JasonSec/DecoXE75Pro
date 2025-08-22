package com.tplink.tpm5.component.more.vlan.repository;

import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVMultiWanProfileBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f65790a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IPTVMultiWanProfileBean f65791b;

    public /* synthetic */ a(k kVar, IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        this.f65790a = kVar;
        this.f65791b = iPTVMultiWanProfileBean;
    }

    public final Object apply(Object obj) {
        return this.f65790a.K(this.f65791b, (Boolean) obj);
    }
}
