package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Executor;

public final /* synthetic */ class b0 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f26354a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CancellationToken f26355b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CancellationTokenSource f26356c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f26357d;

    public /* synthetic */ b0(Executor executor, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, TaskCompletionSource taskCompletionSource) {
        this.f26354a = executor;
        this.f26355b = cancellationToken;
        this.f26356c = cancellationTokenSource;
        this.f26357d = taskCompletionSource;
    }

    public final void execute(Runnable runnable) {
        Executor executor = this.f26354a;
        CancellationToken cancellationToken = this.f26355b;
        CancellationTokenSource cancellationTokenSource = this.f26356c;
        TaskCompletionSource taskCompletionSource = this.f26357d;
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
            } else {
                taskCompletionSource.setException(e10);
            }
            throw e10;
        }
    }
}
