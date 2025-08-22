package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;
import ol.o;

public final class x<T, K> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, K> f89829b;

    /* renamed from: c  reason: collision with root package name */
    final Callable<? extends Collection<? super K>> f89830c;

    static final class a<T, K> extends io.reactivex.internal.observers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final Collection<? super K> f89831f;

        /* renamed from: g  reason: collision with root package name */
        final o<? super T, K> f89832g;

        a(g0<? super T> g0Var, o<? super T, K> oVar, Collection<? super K> collection) {
            super(g0Var);
            this.f89832g = oVar;
            this.f89831f = collection;
        }

        public void clear() {
            this.f89831f.clear();
            super.clear();
        }

        public void onComplete() {
            if (!this.f88004d) {
                this.f88004d = true;
                this.f89831f.clear();
                this.f88001a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88004d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88004d = true;
            this.f89831f.clear();
            this.f88001a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88004d) {
                if (this.f88005e == 0) {
                    try {
                        if (this.f89831f.add(io.reactivex.internal.functions.a.g(this.f89832g.apply(t10), "The keySelector returned a null key"))) {
                            this.f88001a.onNext(t10);
                        }
                    } catch (Throwable th2) {
                        d(th2);
                    }
                } else {
                    this.f88001a.onNext(null);
                }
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
                r4 = this;
            L_0x0000:
                pl.j<T> r0 = r4.f88003c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L_0x001c
                java.util.Collection<? super K> r1 = r4.f89831f
                ol.o<? super T, K> r2 = r4.f89832g
                java.lang.Object r2 = r2.apply(r0)
                java.lang.String r3 = "The keySelector returned a null key"
                java.lang.Object r2 = io.reactivex.internal.functions.a.g(r2, r3)
                boolean r1 = r1.add(r2)
                if (r1 == 0) goto L_0x0000
            L_0x001c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.x.a.poll():java.lang.Object");
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public x(e0<T> e0Var, o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        super(e0Var);
        this.f89829b = oVar;
        this.f89830c = callable;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        try {
            this.f89489a.subscribe(new a(g0Var, this.f89829b, (Collection) io.reactivex.internal.functions.a.g(this.f89830c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
