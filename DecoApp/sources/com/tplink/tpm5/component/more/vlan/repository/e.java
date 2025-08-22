package com.tplink.tpm5.component.more.vlan.repository;

import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVMultiWanProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import ol.o;

public final /* synthetic */ class e implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f65797a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IPTVMultiWanProfileBean f65798b;

    public /* synthetic */ e(k kVar, IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        this.f65797a = kVar;
        this.f65798b = iPTVMultiWanProfileBean;
    }

    public final Object apply(Object obj) {
        return this.f65797a.E(this.f65798b, (InternetProfileInfoBean) obj);
    }
}
