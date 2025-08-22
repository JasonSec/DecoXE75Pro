package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f63587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DHCPServerBean f63588b;

    public /* synthetic */ c(i iVar, DHCPServerBean dHCPServerBean) {
        this.f63587a = iVar;
        this.f63588b = dHCPServerBean;
    }

    public final Object apply(Object obj) {
        return this.f63587a.x(this.f63588b, (Throwable) obj);
    }
}
