package com.tplink.apps.network.cloud.basic.repo.account;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcAccountIntegratedRepository f43659a;

    public /* synthetic */ a(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        this.f43659a = tcAccountIntegratedRepository;
    }

    public final Object call() {
        return TcAccountIntegratedRepository.C3(this.f43659a);
    }
}
