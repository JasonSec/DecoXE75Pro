package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.j;
import io.reactivex.o;
import ol.g;
import org.reactivestreams.p;

public final class v<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final g<? super T> f88845c;

    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final g<? super T> f88846f;

        a(pl.a<? super T> aVar, g<? super T> gVar) {
            super(aVar);
            this.f88846f = gVar;
        }

        public void onNext(T t10) {
            this.f90287a.onNext(t10);
            if (this.f90291e == 0) {
                try {
                    this.f88846f.accept(t10);
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        public boolean p(T t10) {
            boolean p10 = this.f90287a.p(t10);
            try {
                this.f88846f.accept(t10);
            } catch (Throwable th2) {
                d(th2);
            }
            return p10;
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.f90289c.poll();
            if (poll != null) {
                this.f88846f.accept(poll);
            }
            return poll;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final g<? super T> f88847f;

        b(p<? super T> pVar, g<? super T> gVar) {
            super(pVar);
            this.f88847f = gVar;
        }

        public void onNext(T t10) {
            if (!this.f90295d) {
                this.f90292a.onNext(t10);
                if (this.f90296e == 0) {
                    try {
                        this.f88847f.accept(t10);
                    } catch (Throwable th2) {
                        d(th2);
                    }
                }
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.f90294c.poll();
            if (poll != null) {
                this.f88847f.accept(poll);
            }
            return poll;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public v(j<T> jVar, g<? super T> gVar) {
        super(jVar);
        this.f88845c = gVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        o oVar;
        j<T> jVar;
        if (pVar instanceof pl.a) {
            jVar = this.f88548b;
            oVar = new a((pl.a) pVar, this.f88845c);
        } else {
            jVar = this.f88548b;
            oVar = new b(pVar, this.f88845c);
        }
        jVar.k6(oVar);
    }
}
