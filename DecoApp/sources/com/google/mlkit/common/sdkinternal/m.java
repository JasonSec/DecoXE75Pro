package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzpb;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@KeepForSdk
public abstract class m {
    @NonNull
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    protected final p f26390a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f26391b;

    /* renamed from: c  reason: collision with root package name */
    private final AtomicBoolean f26392c;

    public m() {
        this.f26391b = new AtomicInteger(0);
        this.f26392c = new AtomicBoolean(false);
        this.f26390a = new p();
    }

    @KeepForSdk
    protected m(@NonNull p pVar) {
        this.f26391b = new AtomicInteger(0);
        this.f26392c = new AtomicBoolean(false);
        this.f26390a = pVar;
    }

    @NonNull
    @KeepForSdk
    public <T> Task<T> a(@NonNull Executor executor, @NonNull Callable<T> callable, @NonNull CancellationToken cancellationToken) {
        Preconditions.checkState(this.f26391b.get() > 0);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f26390a.b(new b0(executor, cancellationToken, cancellationTokenSource, taskCompletionSource), new c0(this, cancellationToken, cancellationTokenSource, callable, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @KeepForSdk
    public boolean b() {
        return this.f26392c.get();
    }

    @WorkerThread
    @VisibleForTesting
    @KeepForSdk
    public abstract void c() throws MlKitException;

    @KeepForSdk
    public void d() {
        this.f26391b.incrementAndGet();
    }

    /* access modifiers changed from: protected */
    @WorkerThread
    @KeepForSdk
    public abstract void e();

    @KeepForSdk
    public void f(@NonNull Executor executor) {
        g(executor);
    }

    @NonNull
    @KeepForSdk
    public Task<Void> g(@NonNull Executor executor) {
        Preconditions.checkState(this.f26391b.get() > 0);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f26390a.b(executor, new a0(this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void h(CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        if (cancellationToken.isCancellationRequested()) {
            cancellationTokenSource.cancel();
            return;
        }
        try {
            if (!this.f26392c.get()) {
                c();
                this.f26392c.set(true);
            }
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
                return;
            }
            Object call = callable.call();
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
            } else {
                taskCompletionSource.setResult(call);
            }
        } catch (RuntimeException e10) {
            throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e10);
        } catch (Exception e11) {
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
            } else {
                taskCompletionSource.setException(e11);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void i(TaskCompletionSource taskCompletionSource) {
        int decrementAndGet = this.f26391b.decrementAndGet();
        Preconditions.checkState(decrementAndGet >= 0);
        if (decrementAndGet == 0) {
            e();
            this.f26392c.set(false);
        }
        zzpb.zza();
        taskCompletionSource.setResult(null);
    }
}
