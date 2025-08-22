package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.q;

public final class f<T> extends CountDownLatch implements o<T>, Future<T>, q {

    /* renamed from: a  reason: collision with root package name */
    T f90301a;

    /* renamed from: b  reason: collision with root package name */
    Throwable f90302b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<q> f90303c = new AtomicReference<>();

    public f() {
        super(1);
    }

    public void cancel() {
    }

    public boolean cancel(boolean z10) {
        q qVar;
        SubscriptionHelper subscriptionHelper;
        do {
            qVar = this.f90303c.get();
            if (qVar == this || qVar == (subscriptionHelper = SubscriptionHelper.CANCELLED)) {
                return false;
            }
        } while (!androidx.camera.view.o.a(this.f90303c, qVar, subscriptionHelper));
        if (qVar != null) {
            qVar.cancel();
        }
        countDown();
        return true;
    }

    public T get() throws InterruptedException, ExecutionException {
        if (getCount() != 0) {
            c.b();
            await();
        }
        if (!isCancelled()) {
            Throwable th2 = this.f90302b;
            if (th2 == null) {
                return this.f90301a;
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
            Throwable th2 = this.f90302b;
            if (th2 == null) {
                return this.f90301a;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }

    public boolean isCancelled() {
        return this.f90303c.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean isDone() {
        return getCount() == 0;
    }

    public void onComplete() {
        q qVar;
        if (this.f90301a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            qVar = this.f90303c.get();
            if (qVar == this || qVar == SubscriptionHelper.CANCELLED) {
                return;
            }
        } while (!androidx.camera.view.o.a(this.f90303c, qVar, this));
        countDown();
    }

    public void onError(Throwable th2) {
        q qVar;
        do {
            qVar = this.f90303c.get();
            if (qVar == this || qVar == SubscriptionHelper.CANCELLED) {
                a.Y(th2);
                return;
            }
            this.f90302b = th2;
        } while (!androidx.camera.view.o.a(this.f90303c, qVar, this));
        countDown();
    }

    public void onNext(T t10) {
        if (this.f90301a != null) {
            this.f90303c.get().cancel();
            onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.f90301a = t10;
    }

    public void onSubscribe(q qVar) {
        SubscriptionHelper.setOnce(this.f90303c, qVar, Long.MAX_VALUE);
    }

    public void request(long j10) {
    }
}
