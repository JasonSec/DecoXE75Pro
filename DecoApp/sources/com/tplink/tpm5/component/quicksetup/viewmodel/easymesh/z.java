package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.repository.c;
import ol.o;

public final /* synthetic */ class z implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f78864a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f78865b;

    public /* synthetic */ z(a0 a0Var, c cVar) {
        this.f78864a = a0Var;
        this.f78865b = cVar;
    }

    public final Object apply(Object obj) {
        return this.f78864a.F(this.f78865b, (QsNegotiationResult) obj);
    }
}
