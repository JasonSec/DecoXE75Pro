package com.tplink.tpm5.component.more.routestatic.repository;

import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteStaticRemoveResult;
import java.util.List;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f64652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f64653b;

    public /* synthetic */ e(g gVar, List list) {
        this.f64652a = gVar;
        this.f64653b = list;
    }

    public final void accept(Object obj) {
        this.f64652a.u(this.f64653b, (RouteStaticRemoveResult) obj);
    }
}
