package com.tplink.apps.network.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TmpNetworkBoundResource f44681a;

    public /* synthetic */ d(TmpNetworkBoundResource tmpNetworkBoundResource) {
        this.f44681a = tmpNetworkBoundResource;
    }

    public final Object call() {
        return TmpNetworkBoundResource.M(this.f44681a);
    }
}
