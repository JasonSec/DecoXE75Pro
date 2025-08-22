package com.tplink.libtpnetwork.mesh.global;

import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshNetworkManager f56202a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56203b;

    public /* synthetic */ c(MeshNetworkManager meshNetworkManager, String str) {
        this.f56202a = meshNetworkManager;
        this.f56203b = str;
    }

    public final void accept(Object obj) {
        this.f56202a.G3(this.f56203b, (String) obj);
    }
}
