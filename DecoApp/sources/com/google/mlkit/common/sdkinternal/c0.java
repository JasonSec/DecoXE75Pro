package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;

public final /* synthetic */ class c0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f26359a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CancellationToken f26360b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CancellationTokenSource f26361c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Callable f26362d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f26363e;

    public /* synthetic */ c0(m mVar, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        this.f26359a = mVar;
        this.f26360b = cancellationToken;
        this.f26361c = cancellationTokenSource;
        this.f26362d = callable;
        this.f26363e = taskCompletionSource;
    }

    public final void run() {
        this.f26359a.h(this.f26360b, this.f26361c, this.f26362d, this.f26363e);
    }
}
