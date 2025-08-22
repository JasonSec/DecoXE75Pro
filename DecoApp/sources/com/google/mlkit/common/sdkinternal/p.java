package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

@KeepForSdk
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final Object f26492a = new Object();
    @GuardedBy("lock")

    /* renamed from: b  reason: collision with root package name */
    private boolean f26493b;
    @GuardedBy("lock")

    /* renamed from: c  reason: collision with root package name */
    private final Queue f26494c = new ArrayDeque();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference f26495d = new AtomicReference();

    /* access modifiers changed from: private */
    public final void e() {
        synchronized (this.f26492a) {
            if (this.f26494c.isEmpty()) {
                this.f26493b = false;
                return;
            }
            k0 k0Var = (k0) this.f26494c.remove();
            f(k0Var.f26384a, k0Var.f26385b);
        }
    }

    private final void f(Executor executor, Runnable runnable) {
        try {
            executor.execute(new i0(this, runnable));
        } catch (RejectedExecutionException unused) {
            e();
        }
    }

    @KeepForSdk
    public void a() {
        Preconditions.checkState(Thread.currentThread().equals(this.f26495d.get()));
    }

    @KeepForSdk
    public void b(@NonNull Executor executor, @NonNull Runnable runnable) {
        synchronized (this.f26492a) {
            if (this.f26493b) {
                this.f26494c.add(new k0(executor, runnable, (j0) null));
                return;
            }
            this.f26493b = true;
            f(executor, runnable);
        }
    }
}
