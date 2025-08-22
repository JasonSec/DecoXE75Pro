package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.e0;
import io.reactivex.g0;
import ol.g;

public final class z<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final g<? super T> f89874b;

    static final class a<T> extends io.reactivex.internal.observers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final g<? super T> f89875f;

        a(g0<? super T> g0Var, g<? super T> gVar) {
            super(g0Var);
            this.f89875f = gVar;
        }

        public void onNext(T t10) {
            this.f88001a.onNext(t10);
            if (this.f88005e == 0) {
                try {
                    this.f89875f.accept(t10);
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.f88003c.poll();
            if (poll != null) {
                this.f89875f.accept(poll);
            }
            return poll;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public z(e0<T> e0Var, g<? super T> gVar) {
        super(e0Var);
        this.f89874b = gVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89874b));
    }
}
