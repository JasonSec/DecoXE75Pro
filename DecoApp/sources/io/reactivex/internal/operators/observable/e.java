package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.r;

public final class e<T> extends a<T, Boolean> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89552b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super Boolean> f89553a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89554b;

        /* renamed from: c  reason: collision with root package name */
        b f89555c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89556d;

        a(g0<? super Boolean> g0Var, r<? super T> rVar) {
            this.f89553a = g0Var;
            this.f89554b = rVar;
        }

        public void dispose() {
            this.f89555c.dispose();
        }

        public boolean isDisposed() {
            return this.f89555c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89556d) {
                this.f89556d = true;
                this.f89553a.onNext(Boolean.TRUE);
                this.f89553a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89556d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89556d = true;
            this.f89553a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89556d) {
                try {
                    if (!this.f89554b.test(t10)) {
                        this.f89556d = true;
                        this.f89555c.dispose();
                        this.f89553a.onNext(Boolean.FALSE);
                        this.f89553a.onComplete();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89555c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89555c, bVar)) {
                this.f89555c = bVar;
                this.f89553a.onSubscribe(this);
            }
        }
    }

    public e(e0<T> e0Var, r<? super T> rVar) {
        super(e0Var);
        this.f89552b = rVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super Boolean> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89552b));
    }
}
