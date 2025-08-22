package com.tplink.tpm5.component.more.workingmode.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class p implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f72081a;

    public /* synthetic */ p(int i10) {
        this.f72081a = i10;
    }

    public final Object apply(Object obj) {
        return ((z) obj).delay((long) this.f72081a, TimeUnit.SECONDS);
    }
}
