package com.tplink.tpm5.component.smart.repository;

import io.reactivex.b0;
import io.reactivex.c0;
import java.util.List;

public final /* synthetic */ class o implements c0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoIoTManagementRepository f79277a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f79278b;

    public /* synthetic */ o(TopoIoTManagementRepository topoIoTManagementRepository, List list) {
        this.f79277a = topoIoTManagementRepository;
        this.f79278b = list;
    }

    public final void subscribe(b0 b0Var) {
        TopoIoTManagementRepository.c0(this.f79277a, this.f79278b, b0Var);
    }
}
