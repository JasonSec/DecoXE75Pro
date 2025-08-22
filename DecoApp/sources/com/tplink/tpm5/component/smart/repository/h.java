package com.tplink.tpm5.component.smart.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoIoTManagementRepository f79257a;

    public /* synthetic */ h(TopoIoTManagementRepository topoIoTManagementRepository) {
        this.f79257a = topoIoTManagementRepository;
    }

    public final Object call() {
        return TopoIoTManagementRepository.S(this.f79257a);
    }
}
