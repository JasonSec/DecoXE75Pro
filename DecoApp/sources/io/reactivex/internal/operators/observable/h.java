package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.z;
import ol.r;
import pl.d;

public final class h<T> extends i0<Boolean> implements d<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89596a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89597b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Boolean> f89598a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89599b;

        /* renamed from: c  reason: collision with root package name */
        b f89600c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89601d;

        a(l0<? super Boolean> l0Var, r<? super T> rVar) {
            this.f89598a = l0Var;
            this.f89599b = rVar;
        }

        public void dispose() {
            this.f89600c.dispose();
        }

        public boolean isDisposed() {
            return this.f89600c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89601d) {
                this.f89601d = true;
                this.f89598a.onSuccess(Boolean.FALSE);
            }
        }

        public void onError(Throwable th2) {
            if (this.f89601d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89601d = true;
            this.f89598a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89601d) {
                try {
                    if (this.f89599b.test(t10)) {
                        this.f89601d = true;
                        this.f89600c.dispose();
                        this.f89598a.onSuccess(Boolean.TRUE);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89600c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89600c, bVar)) {
                this.f89600c = bVar;
                this.f89598a.onSubscribe(this);
            }
        }
    }

    public h(e0<T> e0Var, r<? super T> rVar) {
        this.f89596a = e0Var;
        this.f89597b = rVar;
    }

    public z<Boolean> b() {
        return io.reactivex.plugins.a.R(new g(this.f89596a, this.f89597b));
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f89596a.subscribe(new a(l0Var, this.f89597b));
    }
}
