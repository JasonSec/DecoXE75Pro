package com.tplink.base.ndt7;

import gb.k;
import java.util.concurrent.Semaphore;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NDTTest f45287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f45288b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Semaphore f45289c;

    public /* synthetic */ c(NDTTest nDTTest, k kVar, Semaphore semaphore) {
        this.f45287a = nDTTest;
        this.f45288b = kVar;
        this.f45289c = semaphore;
    }

    public final void run() {
        NDTTest.selectTestType$lambda$1(this.f45287a, this.f45288b, this.f45289c);
    }
}
