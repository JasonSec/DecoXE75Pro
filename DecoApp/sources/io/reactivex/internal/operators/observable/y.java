package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.e0;
import io.reactivex.g0;
import ol.d;
import ol.o;

public final class y<T, K> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, K> f89844b;

    /* renamed from: c  reason: collision with root package name */
    final d<? super K, ? super K> f89845c;

    static final class a<T, K> extends io.reactivex.internal.observers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final o<? super T, K> f89846f;

        /* renamed from: g  reason: collision with root package name */
        final d<? super K, ? super K> f89847g;

        /* renamed from: h  reason: collision with root package name */
        K f89848h;

        /* renamed from: i  reason: collision with root package name */
        boolean f89849i;

        a(g0<? super T> g0Var, o<? super T, K> oVar, d<? super K, ? super K> dVar) {
            super(g0Var);
            this.f89846f = oVar;
            this.f89847g = dVar;
        }

        public void onNext(T t10) {
            if (!this.f88004d) {
                if (this.f88005e == 0) {
                    try {
                        K apply = this.f89846f.apply(t10);
                        if (this.f89849i) {
                            boolean a10 = this.f89847g.a(this.f89848h, apply);
                            this.f89848h = apply;
                            if (a10) {
                                return;
                            }
                        } else {
                            this.f89849i = true;
                            this.f89848h = apply;
                        }
                    } catch (Throwable th2) {
                        d(th2);
                        return;
                    }
                }
                this.f88001a.onNext(t10);
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll;
            boolean a10;
            do {
                poll = this.f88003c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f89846f.apply(poll);
                if (!this.f89849i) {
                    this.f89849i = true;
                    this.f89848h = apply;
                    return poll;
                }
                a10 = this.f89847g.a(this.f89848h, apply);
                this.f89848h = apply;
            } while (a10);
            return poll;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public y(e0<T> e0Var, o<? super T, K> oVar, d<? super K, ? super K> dVar) {
        super(e0Var);
        this.f89844b = oVar;
        this.f89845c = dVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89844b, this.f89845c));
    }
}
