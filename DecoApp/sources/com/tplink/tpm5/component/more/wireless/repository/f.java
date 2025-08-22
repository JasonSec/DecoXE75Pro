package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import ol.o;

public final /* synthetic */ class f implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f70990a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CaptivePortalBean f70991b;

    public /* synthetic */ f(i iVar, CaptivePortalBean captivePortalBean) {
        this.f70990a = iVar;
        this.f70991b = captivePortalBean;
    }

    public final Object apply(Object obj) {
        return this.f70990a.m(this.f70991b, (Boolean) obj);
    }
}
