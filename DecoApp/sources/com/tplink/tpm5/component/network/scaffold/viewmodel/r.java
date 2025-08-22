package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import ol.a;

public final /* synthetic */ class r implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75086a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomeCareOwnerBean f75087b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75088c;

    public /* synthetic */ r(s1 s1Var, HomeCareOwnerBean homeCareOwnerBean, ClientBean clientBean) {
        this.f75086a = s1Var;
        this.f75087b = homeCareOwnerBean;
        this.f75088c = clientBean;
    }

    public final void run() {
        this.f75086a.d3(this.f75087b, this.f75088c);
    }
}
