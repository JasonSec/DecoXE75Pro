package com.tplink.tpm5.component.more.routestatic.repository;

import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f64650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RouteStaticBean f64651b;

    public /* synthetic */ d(g gVar, RouteStaticBean routeStaticBean) {
        this.f64650a = gVar;
        this.f64651b = routeStaticBean;
    }

    public final void accept(Object obj) {
        this.f64650a.t(this.f64651b, (b) obj);
    }
}
