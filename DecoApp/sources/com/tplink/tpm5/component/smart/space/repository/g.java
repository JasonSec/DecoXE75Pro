package com.tplink.tpm5.component.smart.space.repository;

import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import ol.o;

public final /* synthetic */ class g implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f79370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpaceBean f79371b;

    public /* synthetic */ g(h hVar, SpaceBean spaceBean) {
        this.f79370a = hVar;
        this.f79371b = spaceBean;
    }

    public final Object apply(Object obj) {
        return this.f79370a.A(this.f79371b, (Throwable) obj);
    }
}
