package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class k implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25888a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f25889b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f25890c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f25891d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f25892e;

    public /* synthetic */ k(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        this.f25888a = delegatingScheduledExecutorService;
        this.f25889b = runnable;
        this.f25890c = j10;
        this.f25891d = j11;
        this.f25892e = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f25888a.lambda$scheduleAtFixedRate$8(this.f25889b, this.f25890c, this.f25891d, this.f25892e, completer);
    }
}
