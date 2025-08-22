package io.reactivex.internal.schedulers;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

final class d implements Callable<Void>, b {

    /* renamed from: f  reason: collision with root package name */
    static final FutureTask<Void> f90220f = new FutureTask<>(Functions.f87960b, (Object) null);

    /* renamed from: a  reason: collision with root package name */
    final Runnable f90221a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<Future<?>> f90222b = new AtomicReference<>();

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<Future<?>> f90223c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    final ExecutorService f90224d;

    /* renamed from: e  reason: collision with root package name */
    Thread f90225e;

    d(Runnable runnable, ExecutorService executorService) {
        this.f90221a = runnable;
        this.f90224d = executorService;
    }

    /* renamed from: a */
    public Void call() throws Exception {
        this.f90225e = Thread.currentThread();
        try {
            this.f90221a.run();
            c(this.f90224d.submit(this));
            this.f90225e = null;
        } catch (Throwable th2) {
            this.f90225e = null;
            a.Y(th2);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void b(Future<?> future) {
        Future future2;
        do {
            future2 = this.f90223c.get();
            if (future2 == f90220f) {
                future.cancel(this.f90225e != Thread.currentThread());
                return;
            }
        } while (!o.a(this.f90223c, future2, future));
    }

    /* access modifiers changed from: package-private */
    public void c(Future<?> future) {
        Future future2;
        do {
            future2 = this.f90222b.get();
            if (future2 == f90220f) {
                future.cancel(this.f90225e != Thread.currentThread());
                return;
            }
        } while (!o.a(this.f90222b, future2, future));
    }

    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f90223c;
        Future future = f90220f;
        Future andSet = atomicReference.getAndSet(future);
        boolean z10 = true;
        if (!(andSet == null || andSet == future)) {
            andSet.cancel(this.f90225e != Thread.currentThread());
        }
        Future andSet2 = this.f90222b.getAndSet(future);
        if (andSet2 != null && andSet2 != future) {
            if (this.f90225e == Thread.currentThread()) {
                z10 = false;
            }
            andSet2.cancel(z10);
        }
    }

    public boolean isDisposed() {
        return this.f90223c.get() == f90220f;
    }
}
