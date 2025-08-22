package io.reactivex.internal.operators.maybe;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import pl.c;

public final class x<T> extends io.reactivex.a implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89086a;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final d f89087a;

        /* renamed from: b  reason: collision with root package name */
        b f89088b;

        a(d dVar) {
            this.f89087a = dVar;
        }

        public void dispose() {
            this.f89088b.dispose();
            this.f89088b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89088b.isDisposed();
        }

        public void onComplete() {
            this.f89088b = DisposableHelper.DISPOSED;
            this.f89087a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89088b = DisposableHelper.DISPOSED;
            this.f89087a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89088b, bVar)) {
                this.f89088b = bVar;
                this.f89087a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89088b = DisposableHelper.DISPOSED;
            this.f89087a.onComplete();
        }
    }

    public x(w<T> wVar) {
        this.f89086a = wVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f89086a.a(new a(dVar));
    }

    public q<T> d() {
        return io.reactivex.plugins.a.Q(new w(this.f89086a));
    }
}
