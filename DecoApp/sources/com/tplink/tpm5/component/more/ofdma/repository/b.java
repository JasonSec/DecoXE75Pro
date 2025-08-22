package com.tplink.tpm5.component.more.ofdma.repository;

import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f64008a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OfdmaBean f64009b;

    public /* synthetic */ b(d dVar, OfdmaBean ofdmaBean) {
        this.f64008a = dVar;
        this.f64009b = ofdmaBean;
    }

    public final Object apply(Object obj) {
        return this.f64008a.j(this.f64009b, (Boolean) obj);
    }
}
