package io.reactivex.internal.operators.single;

import io.reactivex.annotations.Experimental;
import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.y;
import ol.o;

@Experimental
public final class e<T, R> extends q<R> {

    /* renamed from: a  reason: collision with root package name */
    final i0<T> f90080a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, y<R>> f90081b;

    static final class a<T, R> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super R> f90082a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, y<R>> f90083b;

        /* renamed from: c  reason: collision with root package name */
        b f90084c;

        a(t<? super R> tVar, o<? super T, y<R>> oVar) {
            this.f90082a = tVar;
            this.f90083b = oVar;
        }

        public void dispose() {
            this.f90084c.dispose();
        }

        public boolean isDisposed() {
            return this.f90084c.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f90082a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f90084c, bVar)) {
                this.f90084c = bVar;
                this.f90082a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                y yVar = (y) io.reactivex.internal.functions.a.g(this.f90083b.apply(t10), "The selector returned a null Notification");
                if (yVar.h()) {
                    this.f90082a.onSuccess(yVar.e());
                } else if (yVar.f()) {
                    this.f90082a.onComplete();
                } else {
                    this.f90082a.onError(yVar.d());
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f90082a.onError(th2);
            }
        }
    }

    public e(i0<T> i0Var, o<? super T, y<R>> oVar) {
        this.f90080a = i0Var;
        this.f90081b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        this.f90080a.a(new a(tVar, this.f90081b));
    }
}
