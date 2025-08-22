package com.google.mlkit.common.internal.model;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.model.a;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f26312a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f26313b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f26314c;

    public /* synthetic */ f(j jVar, a aVar, TaskCompletionSource taskCompletionSource) {
        this.f26312a = jVar;
        this.f26313b = aVar;
        this.f26314c = taskCompletionSource;
    }

    public final void run() {
        this.f26312a.f(this.f26313b, this.f26314c);
    }
}
