package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f76204a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f76205b;

    public /* synthetic */ c(d dVar, OwnerBean ownerBean) {
        this.f76204a = dVar;
        this.f76205b = ownerBean;
    }

    public final void accept(Object obj) {
        this.f76204a.v(this.f76205b, (Throwable) obj);
    }
}
