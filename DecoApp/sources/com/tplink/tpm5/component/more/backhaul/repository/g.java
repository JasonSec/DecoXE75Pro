package com.tplink.tpm5.component.more.backhaul.repository;

import com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f61347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f61348b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DedicatedBackhaulBean f61349c;

    public /* synthetic */ g(k kVar, long j10, DedicatedBackhaulBean dedicatedBackhaulBean) {
        this.f61347a = kVar;
        this.f61348b = j10;
        this.f61349c = dedicatedBackhaulBean;
    }

    public final Object call() {
        return this.f61347a.k(this.f61348b, this.f61349c);
    }
}
