package io.reactivex.internal.observers;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.l0;
import io.reactivex.t;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class f<T> extends CountDownLatch implements l0<T>, d, t<T> {

    /* renamed from: a  reason: collision with root package name */
    T f88010a;

    /* renamed from: b  reason: collision with root package name */
    Throwable f88011b;

    /* renamed from: c  reason: collision with root package name */
    b f88012c;

    /* renamed from: d  reason: collision with root package name */
    volatile boolean f88013d;

    public f() {
        super(1);
    }

    public boolean a(long j10, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                c.b();
                if (!await(j10, timeUnit)) {
                    f();
                    return false;
                }
            } catch (InterruptedException e10) {
                f();
                throw ExceptionHelper.f(e10);
            }
        }
        Throwable th2 = this.f88011b;
        if (th2 == null) {
            return true;
        }
        throw ExceptionHelper.f(th2);
    }

    public T b() {
        if (getCount() != 0) {
            try {
                c.b();
                await();
            } catch (InterruptedException e10) {
                f();
                throw ExceptionHelper.f(e10);
            }
        }
        Throwable th2 = this.f88011b;
        if (th2 == null) {
            return this.f88010a;
        }
        throw ExceptionHelper.f(th2);
    }

    public T c(T t10) {
        if (getCount() != 0) {
            try {
                c.b();
                await();
            } catch (InterruptedException e10) {
                f();
                throw ExceptionHelper.f(e10);
            }
        }
        Throwable th2 = this.f88011b;
        if (th2 == null) {
            T t11 = this.f88010a;
            return t11 != null ? t11 : t10;
        }
        throw ExceptionHelper.f(th2);
    }

    public Throwable d() {
        if (getCount() != 0) {
            try {
                c.b();
                await();
            } catch (InterruptedException e10) {
                f();
                return e10;
            }
        }
        return this.f88011b;
    }

    public Throwable e(long j10, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                c.b();
                if (!await(j10, timeUnit)) {
                    f();
                    throw ExceptionHelper.f(new TimeoutException(ExceptionHelper.e(j10, timeUnit)));
                }
            } catch (InterruptedException e10) {
                f();
                throw ExceptionHelper.f(e10);
            }
        }
        return this.f88011b;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f88013d = true;
        b bVar = this.f88012c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void onComplete() {
        countDown();
    }

    public void onError(Throwable th2) {
        this.f88011b = th2;
        countDown();
    }

    public void onSubscribe(b bVar) {
        this.f88012c = bVar;
        if (this.f88013d) {
            bVar.dispose();
        }
    }

    public void onSuccess(T t10) {
        this.f88010a = t10;
        countDown();
    }
}
