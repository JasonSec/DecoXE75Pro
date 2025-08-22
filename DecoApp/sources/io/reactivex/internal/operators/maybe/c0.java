package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import ol.o;

public final class c0<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends R> f89001b;

    static final class a<T, R> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super R> f89002a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends R> f89003b;

        /* renamed from: c  reason: collision with root package name */
        b f89004c;

        a(t<? super R> tVar, o<? super T, ? extends R> oVar) {
            this.f89002a = tVar;
            this.f89003b = oVar;
        }

        public void dispose() {
            b bVar = this.f89004c;
            this.f89004c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        public boolean isDisposed() {
            return this.f89004c.isDisposed();
        }

        public void onComplete() {
            this.f89002a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89002a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89004c, bVar)) {
                this.f89004c = bVar;
                this.f89002a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                this.f89002a.onSuccess(io.reactivex.internal.functions.a.g(this.f89003b.apply(t10), "The mapper returned a null item"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89002a.onError(th2);
            }
        }
    }

    public c0(w<T> wVar, o<? super T, ? extends R> oVar) {
        super(wVar);
        this.f89001b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        this.f88987a.a(new a(tVar, this.f89001b));
    }
}
