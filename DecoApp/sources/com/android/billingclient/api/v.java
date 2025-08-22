package com.android.billingclient.api;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

final class v implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final ThreadFactory f18346a = Executors.defaultThreadFactory();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f18347b = new AtomicInteger(1);

    v(f fVar) {
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f18346a.newThread(runnable);
        int andIncrement = this.f18347b.getAndIncrement();
        newThread.setName("PlayBillingLibrary-" + andIncrement);
        return newThread;
    }
}
