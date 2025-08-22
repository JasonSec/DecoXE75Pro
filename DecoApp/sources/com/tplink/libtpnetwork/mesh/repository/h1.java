package com.tplink.libtpnetwork.mesh.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import java.util.concurrent.Callable;

public final /* synthetic */ class h1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f56667a;

    public /* synthetic */ h1(c cVar) {
        this.f56667a = cVar;
    }

    public final Object call() {
        return Boolean.valueOf(this.f56667a.f8());
    }
}
