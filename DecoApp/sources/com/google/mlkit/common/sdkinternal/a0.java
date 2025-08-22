package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f26347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f26348b;

    public /* synthetic */ a0(m mVar, TaskCompletionSource taskCompletionSource) {
        this.f26347a = mVar;
        this.f26348b = taskCompletionSource;
    }

    public final void run() {
        this.f26347a.i(this.f26348b);
    }
}
