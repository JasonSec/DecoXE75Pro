package com.tplink.apps.network.manager;

import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GenericNetworkManager f44347a;

    public /* synthetic */ c(GenericNetworkManager genericNetworkManager) {
        this.f44347a = genericNetworkManager;
    }

    public final Object call() {
        return GenericNetworkManager.F5(this.f44347a);
    }
}
