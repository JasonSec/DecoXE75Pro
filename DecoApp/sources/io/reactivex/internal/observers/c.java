package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

public abstract class c<T> extends CountDownLatch implements g0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    T f88006a;

    /* renamed from: b  reason: collision with root package name */
    Throwable f88007b;

    /* renamed from: c  reason: collision with root package name */
    b f88008c;

    /* renamed from: d  reason: collision with root package name */
    volatile boolean f88009d;

    public c() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.c.b();
                await();
            } catch (InterruptedException e10) {
                dispose();
                throw ExceptionHelper.f(e10);
            }
        }
        Throwable th2 = this.f88007b;
        if (th2 == null) {
            return this.f88006a;
        }
        throw ExceptionHelper.f(th2);
    }

    public final void dispose() {
        this.f88009d = true;
        b bVar = this.f88008c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final boolean isDisposed() {
        return this.f88009d;
    }

    public final void onComplete() {
        countDown();
    }

    public final void onSubscribe(b bVar) {
        this.f88008c = bVar;
        if (this.f88009d) {
            bVar.dispose();
        }
    }
}
