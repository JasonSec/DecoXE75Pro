package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.t;
import io.reactivex.w;
import pl.f;

public final class c<T> extends i0<Boolean> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88996a;

    /* renamed from: b  reason: collision with root package name */
    final Object f88997b;

    static final class a implements t<Object>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Boolean> f88998a;

        /* renamed from: b  reason: collision with root package name */
        final Object f88999b;

        /* renamed from: c  reason: collision with root package name */
        b f89000c;

        a(l0<? super Boolean> l0Var, Object obj) {
            this.f88998a = l0Var;
            this.f88999b = obj;
        }

        public void dispose() {
            this.f89000c.dispose();
            this.f89000c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89000c.isDisposed();
        }

        public void onComplete() {
            this.f89000c = DisposableHelper.DISPOSED;
            this.f88998a.onSuccess(Boolean.FALSE);
        }

        public void onError(Throwable th2) {
            this.f89000c = DisposableHelper.DISPOSED;
            this.f88998a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89000c, bVar)) {
                this.f89000c = bVar;
                this.f88998a.onSubscribe(this);
            }
        }

        public void onSuccess(Object obj) {
            this.f89000c = DisposableHelper.DISPOSED;
            this.f88998a.onSuccess(Boolean.valueOf(io.reactivex.internal.functions.a.c(obj, this.f88999b)));
        }
    }

    public c(w<T> wVar, Object obj) {
        this.f88996a = wVar;
        this.f88997b = obj;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f88996a.a(new a(l0Var, this.f88997b));
    }

    public w<T> source() {
        return this.f88996a;
    }
}
