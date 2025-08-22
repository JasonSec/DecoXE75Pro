package com.google.firebase.crashlytics.internal.send;

import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReportQueue f25925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f25926b;

    public /* synthetic */ c(ReportQueue reportQueue, CountDownLatch countDownLatch) {
        this.f25925a = reportQueue;
        this.f25926b = countDownLatch;
    }

    public final void run() {
        this.f25925a.lambda$flushScheduledReportsIfAble$0(this.f25926b);
    }
}
