package com.tplink.apps.network.manager.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class i0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractNetworkLocalRepository f44476a;

    public /* synthetic */ i0(AbstractNetworkLocalRepository abstractNetworkLocalRepository) {
        this.f44476a = abstractNetworkLocalRepository;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository.K(this.f44476a);
    }
}
