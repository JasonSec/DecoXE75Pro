package com.tplink.apps.network.manager;

import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GenericNetworkManager f44532a;

    public /* synthetic */ s(GenericNetworkManager genericNetworkManager) {
        this.f44532a = genericNetworkManager;
    }

    public final Object call() {
        return GenericNetworkManager.s4(this.f44532a);
    }
}
