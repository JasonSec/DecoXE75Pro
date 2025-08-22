package com.tplink.base.util.speed;

import android.location.Location;
import com.tplink.base.entity.speed.SpeedTestServer;
import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Location f45443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpeedTestServer f45444b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f45445c;

    public /* synthetic */ k(Location location, SpeedTestServer speedTestServer, CountDownLatch countDownLatch) {
        this.f45443a = location;
        this.f45444b = speedTestServer;
        this.f45445c = countDownLatch;
    }

    public final void run() {
        m.T(this.f45443a, this.f45444b, this.f45445c);
    }
}
