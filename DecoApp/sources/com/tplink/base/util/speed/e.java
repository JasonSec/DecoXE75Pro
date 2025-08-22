package com.tplink.base.util.speed;

import com.tplink.base.entity.speed.SpeedTestServer;
import com.tplink.base.util.speed.m;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeedTestServer f45430a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f45431b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m.h f45432c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Set f45433d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ m.j f45434e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ExecutorService f45435f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f45436g;

    public /* synthetic */ e(SpeedTestServer speedTestServer, AtomicBoolean atomicBoolean, m.h hVar, Set set, m.j jVar, ExecutorService executorService, CountDownLatch countDownLatch) {
        this.f45430a = speedTestServer;
        this.f45431b = atomicBoolean;
        this.f45432c = hVar;
        this.f45433d = set;
        this.f45434e = jVar;
        this.f45435f = executorService;
        this.f45436g = countDownLatch;
    }

    public final void run() {
        m.N(this.f45430a, this.f45431b, this.f45432c, this.f45433d, this.f45434e, this.f45435f, this.f45436g);
    }
}
