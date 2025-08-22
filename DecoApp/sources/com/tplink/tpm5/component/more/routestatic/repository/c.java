package com.tplink.tpm5.component.more.routestatic.repository;

import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteStaticAddResult;
import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f64648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RouteStaticBean f64649b;

    public /* synthetic */ c(g gVar, RouteStaticBean routeStaticBean) {
        this.f64648a = gVar;
        this.f64649b = routeStaticBean;
    }

    public final void accept(Object obj) {
        this.f64648a.r(this.f64649b, (RouteStaticAddResult) obj);
    }
}
