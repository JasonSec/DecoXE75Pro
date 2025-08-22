package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import ol.a;

public final /* synthetic */ class f0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75034a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75035b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75036c;

    public /* synthetic */ f0(s1 s1Var, OwnerBean ownerBean, ClientBean clientBean) {
        this.f75034a = s1Var;
        this.f75035b = ownerBean;
        this.f75036c = clientBean;
    }

    public final void run() {
        this.f75034a.b3(this.f75035b, this.f75036c);
    }
}
