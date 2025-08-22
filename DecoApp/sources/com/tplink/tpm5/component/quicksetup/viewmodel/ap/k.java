package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import ol.g;

public final /* synthetic */ class k implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f78591a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f78592b;

    public /* synthetic */ k(l lVar, EnumOperationMode enumOperationMode) {
        this.f78591a = lVar;
        this.f78592b = enumOperationMode;
    }

    public final void accept(Object obj) {
        this.f78591a.r(this.f78592b, (Long) obj);
    }
}
