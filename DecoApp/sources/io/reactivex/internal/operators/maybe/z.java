package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import pl.c;
import pl.f;

public final class z<T> extends i0<Boolean> implements f<T>, c<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89091a;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Boolean> f89092a;

        /* renamed from: b  reason: collision with root package name */
        b f89093b;

        a(l0<? super Boolean> l0Var) {
            this.f89092a = l0Var;
        }

        public void dispose() {
            this.f89093b.dispose();
            this.f89093b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89093b.isDisposed();
        }

        public void onComplete() {
            this.f89093b = DisposableHelper.DISPOSED;
            this.f89092a.onSuccess(Boolean.TRUE);
        }

        public void onError(Throwable th2) {
            this.f89093b = DisposableHelper.DISPOSED;
            this.f89092a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89093b, bVar)) {
                this.f89093b = bVar;
                this.f89092a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89093b = DisposableHelper.DISPOSED;
            this.f89092a.onSuccess(Boolean.FALSE);
        }
    }

    public z(w<T> wVar) {
        this.f89091a = wVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f89091a.a(new a(l0Var));
    }

    public q<Boolean> d() {
        return io.reactivex.plugins.a.Q(new y(this.f89091a));
    }

    public w<T> source() {
        return this.f89091a;
    }
}
