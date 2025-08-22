package com.tplink.apps.network.cloud.basic.repo.app;

import java.util.concurrent.Callable;

public final /* synthetic */ class j implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f43740a;

    public /* synthetic */ j(String str) {
        this.f43740a = str;
    }

    public final Object call() {
        return TcProtocolIntegratedRepository.O2(this.f43740a);
    }
}
