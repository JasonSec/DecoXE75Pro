package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class h implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25876a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f25877b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f25878c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f25879d;

    public /* synthetic */ h(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j10, TimeUnit timeUnit) {
        this.f25876a = delegatingScheduledExecutorService;
        this.f25877b = runnable;
        this.f25878c = j10;
        this.f25879d = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f25876a.lambda$schedule$2(this.f25877b, this.f25878c, this.f25879d, completer);
    }
}
