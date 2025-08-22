package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.q;
import io.reactivex.t;
import ol.r;

public final class n<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f89057a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89058b;

    static final class a<T> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89059a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89060b;

        /* renamed from: c  reason: collision with root package name */
        b f89061c;

        a(t<? super T> tVar, r<? super T> rVar) {
            this.f89059a = tVar;
            this.f89060b = rVar;
        }

        public void dispose() {
            b bVar = this.f89061c;
            this.f89061c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        public boolean isDisposed() {
            return this.f89061c.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f89059a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89061c, bVar)) {
                this.f89061c = bVar;
                this.f89059a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                if (this.f89060b.test(t10)) {
                    this.f89059a.onSuccess(t10);
                } else {
                    this.f89059a.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89059a.onError(th2);
            }
        }
    }

    public n(o0<T> o0Var, r<? super T> rVar) {
        this.f89057a = o0Var;
        this.f89058b = rVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f89057a.a(new a(tVar, this.f89058b));
    }
}
