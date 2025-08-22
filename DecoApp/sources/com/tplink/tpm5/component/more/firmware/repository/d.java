package com.tplink.tpm5.component.more.firmware.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import java.util.concurrent.Callable;

public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f62887a;

    public /* synthetic */ d(c cVar) {
        this.f62887a = cVar;
    }

    public final Object call() {
        return Boolean.valueOf(this.f62887a.x8());
    }
}
