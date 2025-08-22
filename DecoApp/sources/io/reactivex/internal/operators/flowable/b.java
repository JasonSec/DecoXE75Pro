package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.j;
import io.reactivex.y;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;

public final class b<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends T> f88557a;

    static final class a<T> extends io.reactivex.subscribers.b<y<T>> implements Iterator<T> {

        /* renamed from: b  reason: collision with root package name */
        final Semaphore f88558b = new Semaphore(0);

        /* renamed from: c  reason: collision with root package name */
        final AtomicReference<y<T>> f88559c = new AtomicReference<>();

        /* renamed from: d  reason: collision with root package name */
        y<T> f88560d;

        a() {
        }

        /* renamed from: d */
        public void onNext(y<T> yVar) {
            if (this.f88559c.getAndSet(yVar) == null) {
                this.f88558b.release();
            }
        }

        public boolean hasNext() {
            y<T> yVar = this.f88560d;
            if (yVar == null || !yVar.g()) {
                y<T> yVar2 = this.f88560d;
                if ((yVar2 == null || yVar2.h()) && this.f88560d == null) {
                    try {
                        c.b();
                        this.f88558b.acquire();
                        y<T> andSet = this.f88559c.getAndSet((Object) null);
                        this.f88560d = andSet;
                        if (andSet.g()) {
                            throw ExceptionHelper.f(andSet.d());
                        }
                    } catch (InterruptedException e10) {
                        dispose();
                        this.f88560d = y.b(e10);
                        throw ExceptionHelper.f(e10);
                    }
                }
                return this.f88560d.h();
            }
            throw ExceptionHelper.f(this.f88560d.d());
        }

        public T next() {
            if (!hasNext() || !this.f88560d.h()) {
                throw new NoSuchElementException();
            }
            T e10 = this.f88560d.e();
            this.f88560d = null;
            return e10;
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

    public b(o<? extends T> oVar) {
        this.f88557a = oVar;
    }

    public Iterator<T> iterator() {
        a aVar = new a();
        j.Z2(this.f88557a).M3().k6(aVar);
        return aVar;
    }
}
