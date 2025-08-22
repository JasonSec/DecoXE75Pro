package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.manager.model.a;
import java.util.concurrent.Callable;

public final /* synthetic */ class w implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f56614a;

    public /* synthetic */ w(a aVar) {
        this.f56614a = aVar;
    }

    public final Object call() {
        return TopoNetworkCloudRepository.D0(this.f56614a);
    }
}
