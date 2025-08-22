package com.tplink.tpm5.component.network.device.viewmodel;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.g;

public final /* synthetic */ class w2 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2 f73981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f73982b;

    public /* synthetic */ w2(x2 x2Var, AtomicBoolean atomicBoolean) {
        this.f73981a = x2Var;
        this.f73982b = atomicBoolean;
    }

    public final void accept(Object obj) {
        this.f73981a.F2(this.f73982b, (List) obj);
    }
}
