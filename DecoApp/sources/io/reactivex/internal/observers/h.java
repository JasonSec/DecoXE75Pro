package io.reactivex.internal.observers;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.plugins.a;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class h<T> extends CountDownLatch implements g0<T>, Future<T>, b {

    /* renamed from: a  reason: collision with root package name */
    T f88018a;

    /* renamed from: b  reason: collision with root package name */
    Throwable f88019b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<b> f88020c = new AtomicReference<>();

    public h() {
        super(1);
    }

    public boolean cancel(boolean z10) {
        b bVar;
        DisposableHelper disposableHelper;
        do {
            bVar = this.f88020c.get();
            if (bVar == this || bVar == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!o.a(this.f88020c, bVar, disposableHelper));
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
            Throwable th2 = this.f88019b;
            if (th2 == null) {
                return this.f88018a;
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
            Throwable th2 = this.f88019b;
            if (th2 == null) {
                return this.f88018a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f88020c.get());
    }

    public boolean isDisposed() {
        return isDone();
    }

    public boolean isDone() {
        return getCount() == 0;
    }

    public void onComplete() {
        b bVar;
        if (this.f88018a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            bVar = this.f88020c.get();
            if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                return;
            }
        } while (!o.a(this.f88020c, bVar, this));
        countDown();
    }

    public void onError(Throwable th2) {
        b bVar;
        if (this.f88019b == null) {
            this.f88019b = th2;
            do {
                bVar = this.f88020c.get();
                if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                    a.Y(th2);
                    return;
                }
            } while (!o.a(this.f88020c, bVar, this));
            countDown();
            return;
        }
        a.Y(th2);
    }

    public void onNext(T t10) {
        if (this.f88018a != null) {
            this.f88020c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.f88018a = t10;
    }

    public void onSubscribe(b bVar) {
        DisposableHelper.setOnce(this.f88020c, bVar);
    }
}
