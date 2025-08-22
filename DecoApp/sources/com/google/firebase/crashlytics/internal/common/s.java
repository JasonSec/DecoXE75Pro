package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Callable f25914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f25915b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25916c;

    public /* synthetic */ s(Callable callable, Executor executor, TaskCompletionSource taskCompletionSource) {
        this.f25914a = callable;
        this.f25915b = executor;
        this.f25916c = taskCompletionSource;
    }

    public final void run() {
        Utils.lambda$callTask$3(this.f25914a, this.f25915b, this.f25916c);
    }
}
