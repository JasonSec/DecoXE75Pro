package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class c<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88566a;

    /* renamed from: b  reason: collision with root package name */
    final T f88567b;

    static final class a<T> extends io.reactivex.subscribers.a<T> {

        /* renamed from: b  reason: collision with root package name */
        volatile Object f88568b;

        /* renamed from: io.reactivex.internal.operators.flowable.c$a$a  reason: collision with other inner class name */
        final class C0548a implements Iterator<T> {

            /* renamed from: a  reason: collision with root package name */
            private Object f88569a;

            C0548a() {
            }

            public boolean hasNext() {
                Object obj = a.this.f88568b;
                this.f88569a = obj;
                return !NotificationLite.isComplete(obj);
            }

            public T next() {
                Object obj = null;
                try {
                    if (this.f88569a == null) {
                        obj = a.this.f88568b;
                    }
                    if (NotificationLite.isComplete(this.f88569a)) {
                        throw new NoSuchElementException();
                    } else if (!NotificationLite.isError(this.f88569a)) {
                        T value = NotificationLite.getValue(this.f88569a);
                        this.f88569a = obj;
                        return value;
                    } else {
                        throw ExceptionHelper.f(NotificationLite.getError(this.f88569a));
                    }
                } finally {
                    this.f88569a = obj;
                }
            }

            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        a(T t10) {
            this.f88568b = NotificationLite.next(t10);
        }

        public a<T>.defpackage.a d() {
            return new C0548a();
        }

        public void onComplete() {
            this.f88568b = NotificationLite.complete();
        }

        public void onError(Throwable th2) {
            this.f88568b = NotificationLite.error(th2);
        }

        public void onNext(T t10) {
            this.f88568b = NotificationLite.next(t10);
        }
    }

    public c(j<T> jVar, T t10) {
        this.f88566a = jVar;
        this.f88567b = t10;
    }

    public Iterator<T> iterator() {
        a aVar = new a(this.f88567b);
        this.f88566a.k6(aVar);
        return aVar.d();
    }
}
