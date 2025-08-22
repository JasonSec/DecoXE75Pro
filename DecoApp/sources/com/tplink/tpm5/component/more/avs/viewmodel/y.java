package com.tplink.tpm5.component.more.avs.viewmodel;

import com.tplink.tpm5.component.more.avs.repository.bo.ProductMetaInfoBean;
import ol.o;

public final /* synthetic */ class y implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProductMetaInfoBean f61334a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f61335b;

    public /* synthetic */ y(ProductMetaInfoBean productMetaInfoBean, boolean z10) {
        this.f61334a = productMetaInfoBean;
        this.f61335b = z10;
    }

    public final Object apply(Object obj) {
        return h0.f61301l.put(this.f61334a.getDeviceId(), 0);
    }
}
