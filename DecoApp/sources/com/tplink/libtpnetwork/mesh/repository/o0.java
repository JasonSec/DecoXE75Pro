package com.tplink.libtpnetwork.mesh.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result.NegotiationResult;
import ol.g;

public final /* synthetic */ class o0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f56695a;

    public /* synthetic */ o0(c cVar) {
        this.f56695a = cVar;
    }

    public final void accept(Object obj) {
        this.f56695a.I9((NegotiationResult) obj);
    }
}
