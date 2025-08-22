package com.tplink.apps.network.cloud.basic.repo.device;

import java.util.concurrent.Callable;

public final /* synthetic */ class x implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcDeviceIntegratedRepository f43794a;

    public /* synthetic */ x(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        this.f43794a = tcDeviceIntegratedRepository;
    }

    public final Object call() {
        return TcDeviceIntegratedRepository.S3(this.f43794a);
    }
}
