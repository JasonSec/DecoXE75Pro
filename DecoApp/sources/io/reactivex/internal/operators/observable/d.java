package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.y;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class d<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89535a;

    static final class a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        private final b<T> f89536a;

        /* renamed from: b  reason: collision with root package name */
        private final e0<T> f89537b;

        /* renamed from: c  reason: collision with root package name */
        private T f89538c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f89539d = true;

        /* renamed from: e  reason: collision with root package name */
        private boolean f89540e = true;

        /* renamed from: f  reason: collision with root package name */
        private Throwable f89541f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f89542g;

        a(e0<T> e0Var, b<T> bVar) {
            this.f89537b = e0Var;
            this.f89536a = bVar;
        }

        private boolean a() {
            if (!this.f89542g) {
                this.f89542g = true;
                this.f89536a.c();
                new z0(this.f89537b).subscribe(this.f89536a);
            }
            try {
                y<T> d10 = this.f89536a.d();
                if (d10.h()) {
                    this.f89540e = false;
                    this.f89538c = d10.e();
                    return true;
                }
                this.f89539d = false;
                if (d10.f()) {
                    return false;
                }
                Throwable d11 = d10.d();
                this.f89541f = d11;
                throw ExceptionHelper.f(d11);
            } catch (InterruptedException e10) {
                this.f89536a.dispose();
                this.f89541f = e10;
                throw ExceptionHelper.f(e10);
            }
        }

        public boolean hasNext() {
            Throwable th2 = this.f89541f;
            if (th2 != null) {
                throw ExceptionHelper.f(th2);
            } else if (!this.f89539d) {
                return false;
            } else {
                return !this.f89540e || a();
            }
        }

        public T next() {
            Throwable th2 = this.f89541f;
            if (th2 != null) {
                throw ExceptionHelper.f(th2);
            } else if (hasNext()) {
                this.f89540e = true;
                return this.f89538c;
            } else {
                throw new NoSuchElementException("No more elements");
            }
        }

        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    static final class b<T> extends io.reactivex.observers.d<y<T>> {

        /* renamed from: b  reason: collision with root package name */
        private final BlockingQueue<y<T>> f89543b = new ArrayBlockingQueue(1);

        /* renamed from: c  reason: collision with root package name */
        final AtomicInteger f89544c = new AtomicInteger();

        b() {
        }

        /* renamed from: b */
        public void onNext(y<T> yVar) {
            if (this.f89544c.getAndSet(0) == 1 || !yVar.h()) {
                while (!this.f89543b.offer(yVar)) {
                    y<T> poll = this.f89543b.poll();
                    if (poll != null && !poll.h()) {
                        yVar = poll;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f89544c.set(1);
        }

        public y<T> d() throws InterruptedException {
            c();
            c.b();
            return this.f89543b.take();
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
            io.reactivex.plugins.a.Y(th2);
        }
    }

    public d(e0<T> e0Var) {
        this.f89535a = e0Var;
    }

    public Iterator<T> iterator() {
        return new a(this.f89535a, new b());
    }
}
