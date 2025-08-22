package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.j;
import ol.o;
import org.reactivestreams.p;

public final class p0<T, U> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends U> f88789c;

    static final class a<T, U> extends io.reactivex.internal.subscribers.a<T, U> {

        /* renamed from: f  reason: collision with root package name */
        final o<? super T, ? extends U> f88790f;

        a(pl.a<? super U> aVar, o<? super T, ? extends U> oVar) {
            super(aVar);
            this.f88790f = oVar;
        }

        public void onNext(T t10) {
            if (!this.f90290d) {
                if (this.f90291e != 0) {
                    this.f90287a.onNext(null);
                    return;
                }
                try {
                    this.f90287a.onNext(io.reactivex.internal.functions.a.g(this.f88790f.apply(t10), "The mapper function returned a null value."));
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        public boolean p(T t10) {
            if (this.f90290d) {
                return false;
            }
            try {
                return this.f90287a.p(io.reactivex.internal.functions.a.g(this.f88790f.apply(t10), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                d(th2);
                return true;
            }
        }

        @Nullable
        public U poll() throws Exception {
            T poll = this.f90289c.poll();
            if (poll != null) {
                return io.reactivex.internal.functions.a.g(this.f88790f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    static final class b<T, U> extends io.reactivex.internal.subscribers.b<T, U> {

        /* renamed from: f  reason: collision with root package name */
        final o<? super T, ? extends U> f88791f;

        b(p<? super U> pVar, o<? super T, ? extends U> oVar) {
            super(pVar);
            this.f88791f = oVar;
        }

        public void onNext(T t10) {
            if (!this.f90295d) {
                if (this.f90296e != 0) {
                    this.f90292a.onNext(null);
                    return;
                }
                try {
                    this.f90292a.onNext(io.reactivex.internal.functions.a.g(this.f88791f.apply(t10), "The mapper function returned a null value."));
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        @Nullable
        public U poll() throws Exception {
            T poll = this.f90294c.poll();
            if (poll != null) {
                return io.reactivex.internal.functions.a.g(this.f88791f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public p0(j<T> jVar, o<? super T, ? extends U> oVar) {
        super(jVar);
        this.f88789c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        io.reactivex.o oVar;
        j<T> jVar;
        if (pVar instanceof pl.a) {
            jVar = this.f88548b;
            oVar = new a((pl.a) pVar, this.f88789c);
        } else {
            jVar = this.f88548b;
            oVar = new b(pVar, this.f88789c);
        }
        jVar.k6(oVar);
    }
}
