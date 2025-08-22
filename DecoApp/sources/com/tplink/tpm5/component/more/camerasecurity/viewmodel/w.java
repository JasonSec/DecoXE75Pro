package com.tplink.tpm5.component.more.camerasecurity.viewmodel;

import com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean;
import ol.g;

public final /* synthetic */ class w implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f61841a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutoBlockBean f61842b;

    public /* synthetic */ w(y yVar, AutoBlockBean autoBlockBean) {
        this.f61841a = yVar;
        this.f61842b = autoBlockBean;
    }

    public final void accept(Object obj) {
        this.f61841a.m0(this.f61842b, (Throwable) obj);
    }
}
