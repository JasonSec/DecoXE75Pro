package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.j;
import io.reactivex.y;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.o;

public final class d<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends T> f88579a;

    static final class a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        private final b<T> f88580a;

        /* renamed from: b  reason: collision with root package name */
        private final o<? extends T> f88581b;

        /* renamed from: c  reason: collision with root package name */
        private T f88582c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f88583d = true;

        /* renamed from: e  reason: collision with root package name */
        private boolean f88584e = true;

        /* renamed from: f  reason: collision with root package name */
        private Throwable f88585f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f88586g;

        a(o<? extends T> oVar, b<T> bVar) {
            this.f88581b = oVar;
            this.f88580a = bVar;
        }

        private boolean a() {
            try {
                if (!this.f88586g) {
                    this.f88586g = true;
                    this.f88580a.e();
                    j.Z2(this.f88581b).M3().k6(this.f88580a);
                }
                y<T> f10 = this.f88580a.f();
                if (f10.h()) {
                    this.f88584e = false;
                    this.f88582c = f10.e();
                    return true;
                }
                this.f88583d = false;
                if (f10.f()) {
                    return false;
                }
                if (f10.g()) {
                    Throwable d10 = f10.d();
                    this.f88585f = d10;
                    throw ExceptionHelper.f(d10);
                }
                throw new IllegalStateException("Should not reach here");
            } catch (InterruptedException e10) {
                this.f88580a.dispose();
                this.f88585f = e10;
                throw ExceptionHelper.f(e10);
            }
        }

        public boolean hasNext() {
            Throwable th2 = this.f88585f;
            if (th2 != null) {
                throw ExceptionHelper.f(th2);
            } else if (!this.f88583d) {
                return false;
            } else {
                return !this.f88584e || a();
            }
        }

        public T next() {
            Throwable th2 = this.f88585f;
            if (th2 != null) {
                throw ExceptionHelper.f(th2);
            } else if (hasNext()) {
                this.f88584e = true;
                return this.f88582c;
            } else {
                throw new NoSuchElementException("No more elements");
            }
        }

        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    static final class b<T> extends io.reactivex.subscribers.b<y<T>> {

        /* renamed from: b  reason: collision with root package name */
        private final BlockingQueue<y<T>> f88587b = new ArrayBlockingQueue(1);

        /* renamed from: c  reason: collision with root package name */
        final AtomicInteger f88588c = new AtomicInteger();

        b() {
        }

        /* renamed from: d */
        public void onNext(y<T> yVar) {
            if (this.f88588c.getAndSet(0) == 1 || !yVar.h()) {
                while (!this.f88587b.offer(yVar)) {
                    y<T> poll = this.f88587b.poll();
                    if (poll != null && !poll.h()) {
                        yVar = poll;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f88588c.set(1);
        }

        public y<T> f() throws InterruptedException {
            e();
            c.b();
            return this.f88587b.take();
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
            io.reactivex.plugins.a.Y(th2);
        }
    }

    public d(o<? extends T> oVar) {
        this.f88579a = oVar;
    }

    public Iterator<T> iterator() {
        return new a(this.f88579a, new b());
    }
}
