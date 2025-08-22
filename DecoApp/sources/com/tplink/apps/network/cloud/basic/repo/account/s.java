package com.tplink.apps.network.cloud.basic.repo.account;

import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TcAccountIntegratedRepository f43699a;

    public /* synthetic */ s(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        this.f43699a = tcAccountIntegratedRepository;
    }

    public final Object call() {
        return TcAccountIntegratedRepository.y3(this.f43699a);
    }
}
