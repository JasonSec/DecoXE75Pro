package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;
import ol.c;

public final class e1<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89566a;

    /* renamed from: b  reason: collision with root package name */
    final c<T, T, T> f89567b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89568a;

        /* renamed from: b  reason: collision with root package name */
        final c<T, T, T> f89569b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89570c;

        /* renamed from: d  reason: collision with root package name */
        T f89571d;

        /* renamed from: e  reason: collision with root package name */
        b f89572e;

        a(t<? super T> tVar, c<T, T, T> cVar) {
            this.f89568a = tVar;
            this.f89569b = cVar;
        }

        public void dispose() {
            this.f89572e.dispose();
        }

        public boolean isDisposed() {
            return this.f89572e.isDisposed();
        }

        public void onComplete() {
            if (!this.f89570c) {
                this.f89570c = true;
                T t10 = this.f89571d;
                this.f89571d = null;
                if (t10 != null) {
                    this.f89568a.onSuccess(t10);
                } else {
                    this.f89568a.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89570c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89570c = true;
            this.f89571d = null;
            this.f89568a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89570c) {
                T t11 = this.f89571d;
                if (t11 == null) {
                    this.f89571d = t10;
                    return;
                }
                try {
                    this.f89571d = io.reactivex.internal.functions.a.g(this.f89569b.apply(t11, t10), "The reducer returned a null value");
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89572e.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89572e, bVar)) {
                this.f89572e = bVar;
                this.f89568a.onSubscribe(this);
            }
        }
    }

    public e1(e0<T> e0Var, c<T, T, T> cVar) {
        this.f89566a = e0Var;
        this.f89567b = cVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f89566a.subscribe(new a(tVar, this.f89567b));
    }
}
