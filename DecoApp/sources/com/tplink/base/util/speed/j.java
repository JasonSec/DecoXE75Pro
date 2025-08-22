package com.tplink.base.util.speed;

import com.tplink.base.entity.speed.SpeedTestServer;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConnectionIpInfoResult f45440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpeedTestServer f45441b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f45442c;

    public /* synthetic */ j(ConnectionIpInfoResult connectionIpInfoResult, SpeedTestServer speedTestServer, CountDownLatch countDownLatch) {
        this.f45440a = connectionIpInfoResult;
        this.f45441b = speedTestServer;
        this.f45442c = countDownLatch;
    }

    public final void run() {
        m.U(this.f45440a, this.f45441b, this.f45442c);
    }
}
