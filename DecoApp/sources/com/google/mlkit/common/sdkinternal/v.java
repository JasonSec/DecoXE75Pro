package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Callable f26505a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f26506b;

    public /* synthetic */ v(Callable callable, TaskCompletionSource taskCompletionSource) {
        this.f26505a = callable;
        this.f26506b = taskCompletionSource;
    }

    public final void run() {
        Callable callable = this.f26505a;
        TaskCompletionSource taskCompletionSource = this.f26506b;
        try {
            taskCompletionSource.setResult(callable.call());
        } catch (MlKitException e10) {
            taskCompletionSource.setException(e10);
        } catch (Exception e11) {
            taskCompletionSource.setException(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e11));
        }
    }
}
