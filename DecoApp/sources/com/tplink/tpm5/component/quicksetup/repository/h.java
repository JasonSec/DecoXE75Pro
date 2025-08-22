package com.tplink.tpm5.component.quicksetup.repository;

import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import ol.o;

public final /* synthetic */ class h implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QuickSetupManager f76498a;

    public /* synthetic */ h(QuickSetupManager quickSetupManager) {
        this.f76498a = quickSetupManager;
    }

    public final Object apply(Object obj) {
        return this.f76498a.g3((QsNegotiationResult) obj);
    }
}
