package com.tplink.base.util.speed;

import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.entity.speed.SpeedTestServer;
import com.tplink.base.util.speed.m;
import com.tplink.base.util.v;
import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeedTestServer f45428a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f45429b;

    public /* synthetic */ c(SpeedTestServer speedTestServer, CountDownLatch countDownLatch) {
        this.f45428a = speedTestServer;
        this.f45429b = countDownLatch;
    }

    public final void run() {
        v.l(new PingSetting(m.B(this.f45428a.getHost()), 3, (Integer) null, Float.valueOf(1.0f), (Integer) null, (Float) null), new m.d(this.f45429b, this.f45428a));
    }
}
