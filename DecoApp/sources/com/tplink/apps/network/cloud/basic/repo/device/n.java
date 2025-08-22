package com.tplink.apps.network.cloud.basic.repo.device;

import java.util.concurrent.Callable;

public final /* synthetic */ class n implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcDeviceIntegratedRepository f43785a;

    public /* synthetic */ n(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        this.f43785a = tcDeviceIntegratedRepository;
    }

    public final Object call() {
        return TcDeviceIntegratedRepository.V3(this.f43785a);
    }
}
