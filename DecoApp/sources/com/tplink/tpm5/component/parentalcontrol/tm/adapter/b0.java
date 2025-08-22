package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import gm.a;

public final /* synthetic */ class b0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f75690a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d0.b f75691b;

    public /* synthetic */ b0(OwnerBean ownerBean, d0.b bVar) {
        this.f75690a = ownerBean;
        this.f75691b = bVar;
    }

    public final Object invoke() {
        return g.s(this.f75690a.getName(), this.f75691b.I.f47447p.getText().toString());
    }
}
