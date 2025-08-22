package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25885a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f25886b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f25887c;

    public /* synthetic */ j(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer) {
        this.f25885a = delegatingScheduledExecutorService;
        this.f25886b = runnable;
        this.f25887c = completer;
    }

    public final void run() {
        this.f25885a.lambda$scheduleWithFixedDelay$10(this.f25886b, this.f25887c);
    }
}
