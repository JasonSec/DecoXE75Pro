package io.reactivex.internal.util;

import java.util.concurrent.CountDownLatch;
import ol.a;
import ol.g;

public final class d extends CountDownLatch implements g<Throwable>, a {

    /* renamed from: a  reason: collision with root package name */
    public Throwable f90341a;

    public d() {
        super(1);
    }

    /* renamed from: a */
    public void accept(Throwable th2) {
        this.f90341a = th2;
        countDown();
    }

    public void run() {
        countDown();
    }
}
