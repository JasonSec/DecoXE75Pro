package com.tplink.apps.network.cloud.basic.repo.account;

import java.util.concurrent.Callable;

public final /* synthetic */ class o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcAccountIntegratedRepository f43691a;

    public /* synthetic */ o(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        this.f43691a = tcAccountIntegratedRepository;
    }

    public final Object call() {
        return TcAccountIntegratedRepository.k4(this.f43691a);
    }
}
