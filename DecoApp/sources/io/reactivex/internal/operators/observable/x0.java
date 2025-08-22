package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.e0;
import io.reactivex.g0;
import ol.o;

public final class x0<T, U> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends U> f89833b;

    static final class a<T, U> extends io.reactivex.internal.observers.a<T, U> {

        /* renamed from: f  reason: collision with root package name */
        final o<? super T, ? extends U> f89834f;

        a(g0<? super U> g0Var, o<? super T, ? extends U> oVar) {
            super(g0Var);
            this.f89834f = oVar;
        }

        public void onNext(T t10) {
            if (!this.f88004d) {
                if (this.f88005e != 0) {
                    this.f88001a.onNext(null);
                    return;
                }
                try {
                    this.f88001a.onNext(io.reactivex.internal.functions.a.g(this.f89834f.apply(t10), "The mapper function returned a null value."));
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        @Nullable
        public U poll() throws Exception {
            T poll = this.f88003c.poll();
            if (poll != null) {
                return io.reactivex.internal.functions.a.g(this.f89834f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public x0(e0<T> e0Var, o<? super T, ? extends U> oVar) {
        super(e0Var);
        this.f89833b = oVar;
    }

    public void subscribeActual(g0<? super U> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89833b));
    }
}
