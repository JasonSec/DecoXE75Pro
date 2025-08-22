package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import java.util.NoSuchElementException;

public final class l1<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T> f89647a;

    /* renamed from: b  reason: collision with root package name */
    final T f89648b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f89649a;

        /* renamed from: b  reason: collision with root package name */
        final T f89650b;

        /* renamed from: c  reason: collision with root package name */
        b f89651c;

        /* renamed from: d  reason: collision with root package name */
        T f89652d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89653e;

        a(l0<? super T> l0Var, T t10) {
            this.f89649a = l0Var;
            this.f89650b = t10;
        }

        public void dispose() {
            this.f89651c.dispose();
        }

        public boolean isDisposed() {
            return this.f89651c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89653e) {
                this.f89653e = true;
                T t10 = this.f89652d;
                this.f89652d = null;
                if (t10 == null) {
                    t10 = this.f89650b;
                }
                if (t10 != null) {
                    this.f89649a.onSuccess(t10);
                } else {
                    this.f89649a.onError(new NoSuchElementException());
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89653e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89653e = true;
            this.f89649a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89653e) {
                if (this.f89652d != null) {
                    this.f89653e = true;
                    this.f89651c.dispose();
                    this.f89649a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f89652d = t10;
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89651c, bVar)) {
                this.f89651c = bVar;
                this.f89649a.onSubscribe(this);
            }
        }
    }

    public l1(e0<? extends T> e0Var, T t10) {
        this.f89647a = e0Var;
        this.f89648b = t10;
    }

    public void b1(l0<? super T> l0Var) {
        this.f89647a.subscribe(new a(l0Var, this.f89648b));
    }
}
