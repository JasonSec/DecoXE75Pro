package com.tplink.apps.network.cloud.basic.repo.app;

import java.util.concurrent.Callable;

public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcProtocolIntegratedRepository f43738a;

    public /* synthetic */ h(TcProtocolIntegratedRepository tcProtocolIntegratedRepository) {
        this.f43738a = tcProtocolIntegratedRepository;
    }

    public final Object call() {
        return TcProtocolIntegratedRepository.J2(this.f43738a);
    }
}
