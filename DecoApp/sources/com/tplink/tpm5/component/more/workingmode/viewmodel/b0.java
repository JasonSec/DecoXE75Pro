package com.tplink.tpm5.component.more.workingmode.viewmodel;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import ol.g;

public final /* synthetic */ class b0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f72047a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72048b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f72049c;

    public /* synthetic */ b0(e0 e0Var, String str, EnumOperationMode enumOperationMode) {
        this.f72047a = e0Var;
        this.f72048b = str;
        this.f72049c = enumOperationMode;
    }

    public final void accept(Object obj) {
        this.f72047a.s(this.f72048b, this.f72049c, (WorkingModeResult) obj);
    }
}
