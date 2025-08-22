package com.tplink.apps.network.manager.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class h1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f44474a;

    public /* synthetic */ h1(String str) {
        this.f44474a = str;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository$refreshLocalNetworks$2.d(this.f44474a);
    }
}
