package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;

public final class k1<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89636a;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89637a;

        /* renamed from: b  reason: collision with root package name */
        b f89638b;

        /* renamed from: c  reason: collision with root package name */
        T f89639c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89640d;

        a(t<? super T> tVar) {
            this.f89637a = tVar;
        }

        public void dispose() {
            this.f89638b.dispose();
        }

        public boolean isDisposed() {
            return this.f89638b.isDisposed();
        }

        public void onComplete() {
            if (!this.f89640d) {
                this.f89640d = true;
                T t10 = this.f89639c;
                this.f89639c = null;
                if (t10 == null) {
                    this.f89637a.onComplete();
                } else {
                    this.f89637a.onSuccess(t10);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89640d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89640d = true;
            this.f89637a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89640d) {
                if (this.f89639c != null) {
                    this.f89640d = true;
                    this.f89638b.dispose();
                    this.f89637a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f89639c = t10;
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89638b, bVar)) {
                this.f89638b = bVar;
                this.f89637a.onSubscribe(this);
            }
        }
    }

    public k1(e0<T> e0Var) {
        this.f89636a = e0Var;
    }

    public void s1(t<? super T> tVar) {
        this.f89636a.subscribe(new a(tVar));
    }
}
