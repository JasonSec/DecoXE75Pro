package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import java.util.List;
import ol.o;

public final /* synthetic */ class w implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TssAccountRepository f78861a;

    public /* synthetic */ w(TssAccountRepository tssAccountRepository) {
        this.f78861a = tssAccountRepository;
    }

    public final Object apply(Object obj) {
        return this.f78861a.X2((List) obj);
    }
}
