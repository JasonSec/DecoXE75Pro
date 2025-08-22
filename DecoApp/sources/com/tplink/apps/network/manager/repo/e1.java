package com.tplink.apps.network.manager.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class e1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f44465a;

    public /* synthetic */ e1(String str) {
        this.f44465a = str;
    }

    public final Object call() {
        return AbstractNetworkLocalRepository$getLocalMeshDevice$3.b(this.f44465a);
    }
}
