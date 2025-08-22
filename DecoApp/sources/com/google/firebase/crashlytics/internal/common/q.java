package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class q implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f25912a;

    public /* synthetic */ q(CountDownLatch countDownLatch) {
        this.f25912a = countDownLatch;
    }

    public final Object then(Task task) {
        return this.f25912a.countDown();
    }
}
