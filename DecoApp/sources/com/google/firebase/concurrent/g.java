package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f25873a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f25874b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f25875c;

    public /* synthetic */ g(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer) {
        this.f25873a = delegatingScheduledExecutorService;
        this.f25874b = runnable;
        this.f25875c = completer;
    }

    public final void run() {
        this.f25873a.lambda$scheduleAtFixedRate$7(this.f25874b, this.f25875c);
    }
}
