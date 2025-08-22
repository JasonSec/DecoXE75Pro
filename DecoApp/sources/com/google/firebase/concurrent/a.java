package com.google.firebase.concurrent;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomThreadFactory f25858a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f25859b;

    public /* synthetic */ a(CustomThreadFactory customThreadFactory, Runnable runnable) {
        this.f25858a = customThreadFactory;
        this.f25859b = runnable;
    }

    public final void run() {
        this.f25858a.lambda$newThread$0(this.f25859b);
    }
}
