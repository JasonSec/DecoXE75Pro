package io.reactivex.internal.observers;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.l0;
import io.reactivex.plugins.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class i<T> extends CountDownLatch implements l0<T>, Future<T>, b {

    /* renamed from: a  reason: collision with root package name */
    T f88021a;

    /* renamed from: b  reason: collision with root package name */
    Throwable f88022b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<b> f88023c = new AtomicReference<>();

    public i() {
        super(1);
    }

    public boolean cancel(boolean z10) {
        b bVar;
        DisposableHelper disposableHelper;
        do {
            bVar = this.f88023c.get();
            if (bVar == this || bVar == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!o.a(this.f88023c, bVar, disposableHelper));
        if (bVar != null) {
            bVar.dispose();
        }
        countDown();
        return true;
    }

    public void dispose() {
    }

    public T get() throws InterruptedException, ExecutionException {
        if (getCount() != 0) {
            c.b();
            await();
        }
        if (!isCancelled()) {
            Throwable th2 = this.f88022b;
            if (th2 == null) {
                return this.f88021a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    public T get(long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        if (getCount() != 0) {
            c.b();
            if (!await(j10, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.e(j10, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th2 = this.f88022b;
            if (th2 == null) {
                return this.f88021a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f88023c.get());
    }

    public boolean isDisposed() {
        return isDone();
    }

    public boolean isDone() {
        return getCount() == 0;
    }

    public void onError(Throwable th2) {
        b bVar;
        do {
            bVar = this.f88023c.get();
            if (bVar == DisposableHelper.DISPOSED) {
                a.Y(th2);
                return;
            }
            this.f88022b = th2;
        } while (!o.a(this.f88023c, bVar, this));
        countDown();
    }

    public void onSubscribe(b bVar) {
        DisposableHelper.setOnce(this.f88023c, bVar);
    }

    public void onSuccess(T t10) {
        b bVar = this.f88023c.get();
        if (bVar != DisposableHelper.DISPOSED) {
            this.f88021a = t10;
            o.a(this.f88023c, bVar, this);
            countDown();
        }
    }
}
