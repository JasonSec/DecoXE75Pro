package com.tplink.base.ndt7;

import gb.k;
import java.util.concurrent.Semaphore;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NDTTest f45290a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f45291b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Semaphore f45292c;

    public /* synthetic */ d(NDTTest nDTTest, k kVar, Semaphore semaphore) {
        this.f45290a = nDTTest;
        this.f45291b = kVar;
        this.f45292c = semaphore;
    }

    public final void run() {
        NDTTest.selectTestType$lambda$2(this.f45290a, this.f45291b, this.f45292c);
    }
}
