package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.observers.d;
import io.reactivex.y;
import io.reactivex.z;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

public final class b<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89502a;

    static final class a<T> extends d<y<T>> implements Iterator<T> {

        /* renamed from: b  reason: collision with root package name */
        y<T> f89503b;

        /* renamed from: c  reason: collision with root package name */
        final Semaphore f89504c = new Semaphore(0);

        /* renamed from: d  reason: collision with root package name */
        final AtomicReference<y<T>> f89505d = new AtomicReference<>();

        a() {
        }

        /* renamed from: b */
        public void onNext(y<T> yVar) {
            if (this.f89505d.getAndSet(yVar) == null) {
                this.f89504c.release();
            }
        }

        public boolean hasNext() {
            y<T> yVar = this.f89503b;
            if (yVar == null || !yVar.g()) {
                if (this.f89503b == null) {
                    try {
                        c.b();
                        this.f89504c.acquire();
                        y<T> andSet = this.f89505d.getAndSet((Object) null);
                        this.f89503b = andSet;
                        if (andSet.g()) {
                            throw ExceptionHelper.f(andSet.d());
                        }
                    } catch (InterruptedException e10) {
                        dispose();
                        this.f89503b = y.b(e10);
                        throw ExceptionHelper.f(e10);
                    }
                }
                return this.f89503b.h();
            }
            throw ExceptionHelper.f(this.f89503b.d());
        }

        public T next() {
            if (hasNext()) {
                T e10 = this.f89503b.e();
                this.f89503b = null;
                return e10;
            }
            throw new NoSuchElementException();
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
            io.reactivex.plugins.a.Y(th2);
        }

        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }

    public b(e0<T> e0Var) {
        this.f89502a = e0Var;
    }

    public Iterator<T> iterator() {
        a aVar = new a();
        z.wrap(this.f89502a).materialize().subscribe(aVar);
        return aVar;
    }
}
