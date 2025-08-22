package com.tplink.tpm5.component.quicksetup.viewmodel.common;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import ol.g;

public final /* synthetic */ class y implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t0 f78766a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f78767b;

    public /* synthetic */ y(t0 t0Var, EnumOperationMode enumOperationMode) {
        this.f78766a = t0Var;
        this.f78767b = enumOperationMode;
    }

    public final void accept(Object obj) {
        this.f78766a.C2(this.f78767b, (QsNegotiationResult) obj);
    }
}
