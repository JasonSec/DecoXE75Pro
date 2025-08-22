package com.tplink.tpm5.component.more.workingmode.repository;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import ol.o;

public final /* synthetic */ class h implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f71962a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f71963b;

    public /* synthetic */ h(j jVar, EnumOperationMode enumOperationMode) {
        this.f71962a = jVar;
        this.f71963b = enumOperationMode;
    }

    public final Object apply(Object obj) {
        return this.f71962a.J(this.f71963b, (Throwable) obj);
    }
}
