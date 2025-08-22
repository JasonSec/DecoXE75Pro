package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class c<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89516a;

    /* renamed from: b  reason: collision with root package name */
    final T f89517b;

    static final class a<T> extends io.reactivex.observers.a<T> {

        /* renamed from: b  reason: collision with root package name */
        volatile Object f89518b;

        /* renamed from: io.reactivex.internal.operators.observable.c$a$a  reason: collision with other inner class name */
        final class C0551a implements Iterator<T> {

            /* renamed from: a  reason: collision with root package name */
            private Object f89519a;

            C0551a() {
            }

            public boolean hasNext() {
                Object obj = a.this.f89518b;
                this.f89519a = obj;
                return !NotificationLite.isComplete(obj);
            }

            public T next() {
                Object obj = null;
                try {
                    if (this.f89519a == null) {
                        obj = a.this.f89518b;
                    }
                    if (NotificationLite.isComplete(this.f89519a)) {
                        throw new NoSuchElementException();
                    } else if (!NotificationLite.isError(this.f89519a)) {
                        T value = NotificationLite.getValue(this.f89519a);
                        this.f89519a = obj;
                        return value;
                    } else {
                        throw ExceptionHelper.f(NotificationLite.getError(this.f89519a));
                    }
                } finally {
                    this.f89519a = obj;
                }
            }

            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        a(T t10) {
            this.f89518b = NotificationLite.next(t10);
        }

        public a<T>.defpackage.a c() {
            return new C0551a();
        }

        public void onComplete() {
            this.f89518b = NotificationLite.complete();
        }

        public void onError(Throwable th2) {
            this.f89518b = NotificationLite.error(th2);
        }

        public void onNext(T t10) {
            this.f89518b = NotificationLite.next(t10);
        }
    }

    public c(e0<T> e0Var, T t10) {
        this.f89516a = e0Var;
        this.f89517b = t10;
    }

    public Iterator<T> iterator() {
        a aVar = new a(this.f89517b);
        this.f89516a.subscribe(aVar);
        return aVar.c();
    }
}
