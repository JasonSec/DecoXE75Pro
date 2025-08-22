package com.tplink.apps.network.manager.repo;

import java.util.Map;
import java.util.concurrent.Callable;

public final /* synthetic */ class g1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map f44471a;

    public /* synthetic */ g1(Map map) {
        this.f44471a = map;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository$getLocalNetworks$2.f(this.f44471a);
    }
}
