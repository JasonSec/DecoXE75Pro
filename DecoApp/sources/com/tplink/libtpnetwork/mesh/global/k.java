package com.tplink.libtpnetwork.mesh.global;

import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class k implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshNetworkManager f56210a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56211b;

    public /* synthetic */ k(MeshNetworkManager meshNetworkManager, String str) {
        this.f56210a = meshNetworkManager;
        this.f56211b = str;
    }

    public final void accept(Object obj) {
        this.f56210a.F3(this.f56211b, (b) obj);
    }
}
