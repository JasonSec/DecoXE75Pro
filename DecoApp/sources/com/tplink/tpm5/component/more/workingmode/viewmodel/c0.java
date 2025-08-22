package com.tplink.tpm5.component.more.workingmode.viewmodel;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import ol.g;

public final /* synthetic */ class c0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f72051a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f72052b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f72053c;

    public /* synthetic */ c0(e0 e0Var, EnumOperationMode enumOperationMode, String str) {
        this.f72051a = e0Var;
        this.f72052b = enumOperationMode;
        this.f72053c = str;
    }

    public final void accept(Object obj) {
        this.f72051a.t(this.f72052b, this.f72053c, (Throwable) obj);
    }
}
