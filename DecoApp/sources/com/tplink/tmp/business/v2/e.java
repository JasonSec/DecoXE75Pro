package com.tplink.tmp.business.v2;

import java.util.concurrent.Semaphore;
import ol.a;

public final /* synthetic */ class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Semaphore f57803a;

    public /* synthetic */ e(Semaphore semaphore) {
        this.f57803a = semaphore;
    }

    public final void run() {
        this.f57803a.release();
    }
}
