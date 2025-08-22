package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25866a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f25867b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f25868c;

    public /* synthetic */ d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Callable callable, DelegatingScheduledFuture.Completer completer) {
        this.f25866a = delegatingScheduledExecutorService;
        this.f25867b = callable;
        this.f25868c = completer;
    }

    public final Object call() {
        return this.f25866a.lambda$schedule$4(this.f25867b, this.f25868c);
    }
}
