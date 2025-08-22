package com.tplink.tpm5.component.more.systemtime.repository;

import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemTimeBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f65400a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SystemTimeBean f65401b;

    public /* synthetic */ a(k kVar, SystemTimeBean systemTimeBean) {
        this.f65400a = kVar;
        this.f65401b = systemTimeBean;
    }

    public final Object apply(Object obj) {
        return c.i(this.f65400a, this.f65401b, (Boolean) obj);
    }
}
