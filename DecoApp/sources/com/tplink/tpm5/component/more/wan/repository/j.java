package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import ol.o;

public final /* synthetic */ class j implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f70454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MultiWanProfileBean f70455b;

    public /* synthetic */ j(s sVar, MultiWanProfileBean multiWanProfileBean) {
        this.f70454a = sVar;
        this.f70455b = multiWanProfileBean;
    }

    public final Object apply(Object obj) {
        return this.f70454a.m0(this.f70455b, (Boolean) obj);
    }
}
