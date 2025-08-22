package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import ol.c;

public final class f1<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89580a;

    /* renamed from: b  reason: collision with root package name */
    final R f89581b;

    /* renamed from: c  reason: collision with root package name */
    final c<R, ? super T, R> f89582c;

    static final class a<T, R> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super R> f89583a;

        /* renamed from: b  reason: collision with root package name */
        final c<R, ? super T, R> f89584b;

        /* renamed from: c  reason: collision with root package name */
        R f89585c;

        /* renamed from: d  reason: collision with root package name */
        b f89586d;

        a(l0<? super R> l0Var, c<R, ? super T, R> cVar, R r10) {
            this.f89583a = l0Var;
            this.f89585c = r10;
            this.f89584b = cVar;
        }

        public void dispose() {
            this.f89586d.dispose();
        }

        public boolean isDisposed() {
            return this.f89586d.isDisposed();
        }

        public void onComplete() {
            R r10 = this.f89585c;
            if (r10 != null) {
                this.f89585c = null;
                this.f89583a.onSuccess(r10);
            }
        }

        public void onError(Throwable th2) {
            if (this.f89585c != null) {
                this.f89585c = null;
                this.f89583a.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            R r10 = this.f89585c;
            if (r10 != null) {
                try {
                    this.f89585c = io.reactivex.internal.functions.a.g(this.f89584b.apply(r10, t10), "The reducer returned a null value");
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89586d.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89586d, bVar)) {
                this.f89586d = bVar;
                this.f89583a.onSubscribe(this);
            }
        }
    }

    public f1(e0<T> e0Var, R r10, c<R, ? super T, R> cVar) {
        this.f89580a = e0Var;
        this.f89581b = r10;
        this.f89582c = cVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        this.f89580a.subscribe(new a(l0Var, this.f89582c, this.f89581b));
    }
}
