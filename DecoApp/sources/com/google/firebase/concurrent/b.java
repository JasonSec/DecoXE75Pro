package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class b implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f25861b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f25862c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f25863d;

    public /* synthetic */ b(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Callable callable, long j10, TimeUnit timeUnit) {
        this.f25860a = delegatingScheduledExecutorService;
        this.f25861b = callable;
        this.f25862c = j10;
        this.f25863d = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f25860a.lambda$schedule$5(this.f25861b, this.f25862c, this.f25863d, completer);
    }
}
