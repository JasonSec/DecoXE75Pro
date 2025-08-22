package com.tplink.tpm5.component.more.managers.repository;

import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermission;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f63837a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManagerPermission f63838b;

    public /* synthetic */ b(l lVar, ManagerPermission managerPermission) {
        this.f63837a = lVar;
        this.f63838b = managerPermission;
    }

    public final Object apply(Object obj) {
        return this.f63837a.A(this.f63838b, (Throwable) obj);
    }
}
