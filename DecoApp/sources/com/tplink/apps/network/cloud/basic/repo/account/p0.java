package com.tplink.apps.network.cloud.basic.repo.account;

import java.util.concurrent.Callable;

public final /* synthetic */ class p0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcMFAIntegratedRepository f43694a;

    public /* synthetic */ p0(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        this.f43694a = tcMFAIntegratedRepository;
    }

    public final Object call() {
        return TcMFAIntegratedRepository.f3(this.f43694a);
    }
}
