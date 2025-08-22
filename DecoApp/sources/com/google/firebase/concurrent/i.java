package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class i implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25880a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f25881b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f25882c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f25883d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f25884e;

    public /* synthetic */ i(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        this.f25880a = delegatingScheduledExecutorService;
        this.f25881b = runnable;
        this.f25882c = j10;
        this.f25883d = j11;
        this.f25884e = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f25880a.lambda$scheduleWithFixedDelay$11(this.f25881b, this.f25882c, this.f25883d, this.f25884e, completer);
    }
}
