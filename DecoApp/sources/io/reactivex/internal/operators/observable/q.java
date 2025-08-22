package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.z;
import pl.d;

public final class q<T> extends i0<Long> implements d<Long> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89730a;

    static final class a implements g0<Object>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Long> f89731a;

        /* renamed from: b  reason: collision with root package name */
        b f89732b;

        /* renamed from: c  reason: collision with root package name */
        long f89733c;

        a(l0<? super Long> l0Var) {
            this.f89731a = l0Var;
        }

        public void dispose() {
            this.f89732b.dispose();
            this.f89732b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89732b.isDisposed();
        }

        public void onComplete() {
            this.f89732b = DisposableHelper.DISPOSED;
            this.f89731a.onSuccess(Long.valueOf(this.f89733c));
        }

        public void onError(Throwable th2) {
            this.f89732b = DisposableHelper.DISPOSED;
            this.f89731a.onError(th2);
        }

        public void onNext(Object obj) {
            this.f89733c++;
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89732b, bVar)) {
                this.f89732b = bVar;
                this.f89731a.onSubscribe(this);
            }
        }
    }

    public q(e0<T> e0Var) {
        this.f89730a = e0Var;
    }

    public z<Long> b() {
        return io.reactivex.plugins.a.R(new p(this.f89730a));
    }

    public void b1(l0<? super Long> l0Var) {
        this.f89730a.subscribe(new a(l0Var));
    }
}
