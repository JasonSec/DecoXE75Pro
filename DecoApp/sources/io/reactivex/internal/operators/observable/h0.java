package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import ol.r;

public final class h0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89602b;

    static final class a<T> extends io.reactivex.internal.observers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final r<? super T> f89603f;

        a(g0<? super T> g0Var, r<? super T> rVar) {
            super(g0Var);
            this.f89603f = rVar;
        }

        public void onNext(T t10) {
            if (this.f88005e == 0) {
                try {
                    if (this.f89603f.test(t10)) {
                        this.f88001a.onNext(t10);
                    }
                } catch (Throwable th2) {
                    d(th2);
                }
            } else {
                this.f88001a.onNext(null);
            }
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        @io.reactivex.annotations.Nullable
        public T poll() throws java.lang.Exception {
            /*
                r2 = this;
            L_0x0000:
                pl.j<T> r0 = r2.f88003c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L_0x0010
                ol.r<? super T> r1 = r2.f89603f
                boolean r1 = r1.test(r0)
                if (r1 == 0) goto L_0x0000
            L_0x0010:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.h0.a.poll():java.lang.Object");
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public h0(e0<T> e0Var, r<? super T> rVar) {
        super(e0Var);
        this.f89602b = rVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89602b));
    }
}
