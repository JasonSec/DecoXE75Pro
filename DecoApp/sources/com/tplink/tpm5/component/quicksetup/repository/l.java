package com.tplink.tpm5.component.quicksetup.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import ol.o;

public final /* synthetic */ class l implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QuickSetupManager f76502a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f76503b;

    public /* synthetic */ l(QuickSetupManager quickSetupManager, String str) {
        this.f76502a = quickSetupManager;
        this.f76503b = str;
    }

    public final Object apply(Object obj) {
        return this.f76502a.d3(this.f76503b, (c) obj);
    }
}
