package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.j;
import io.reactivex.o;
import ol.r;
import org.reactivestreams.p;
import pl.l;

public final class c0<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final r<? super T> f88571c;

    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final r<? super T> f88572f;

        a(pl.a<? super T> aVar, r<? super T> rVar) {
            super(aVar);
            this.f88572f = rVar;
        }

        public void onNext(T t10) {
            if (!p(t10)) {
                this.f90288b.request(1);
            }
        }

        public boolean p(T t10) {
            if (this.f90290d) {
                return false;
            }
            if (this.f90291e != 0) {
                return this.f90287a.p(null);
            }
            try {
                return this.f88572f.test(t10) && this.f90287a.p(t10);
            } catch (Throwable th2) {
                d(th2);
                return true;
            }
        }

        @Nullable
        public T poll() throws Exception {
            l<T> lVar = this.f90289c;
            r<? super T> rVar = this.f88572f;
            while (true) {
                T poll = lVar.poll();
                if (poll == null) {
                    return null;
                }
                if (rVar.test(poll)) {
                    return poll;
                }
                if (this.f90291e == 2) {
                    lVar.request(1);
                }
            }
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> implements pl.a<T> {

        /* renamed from: f  reason: collision with root package name */
        final r<? super T> f88573f;

        b(p<? super T> pVar, r<? super T> rVar) {
            super(pVar);
            this.f88573f = rVar;
        }

        public void onNext(T t10) {
            if (!p(t10)) {
                this.f90293b.request(1);
            }
        }

        public boolean p(T t10) {
            if (this.f90295d) {
                return false;
            }
            if (this.f90296e != 0) {
                this.f90292a.onNext(null);
                return true;
            }
            try {
                boolean test = this.f88573f.test(t10);
                if (test) {
                    this.f90292a.onNext(t10);
                }
                return test;
            } catch (Throwable th2) {
                d(th2);
                return true;
            }
        }

        @Nullable
        public T poll() throws Exception {
            l<T> lVar = this.f90294c;
            r<? super T> rVar = this.f88573f;
            while (true) {
                T poll = lVar.poll();
                if (poll == null) {
                    return null;
                }
                if (rVar.test(poll)) {
                    return poll;
                }
                if (this.f90296e == 2) {
                    lVar.request(1);
                }
            }
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public c0(j<T> jVar, r<? super T> rVar) {
        super(jVar);
        this.f88571c = rVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        o oVar;
        j<T> jVar;
        if (pVar instanceof pl.a) {
            jVar = this.f88548b;
            oVar = new a((pl.a) pVar, this.f88571c);
        } else {
            jVar = this.f88548b;
            oVar = new b(pVar, this.f88571c);
        }
        jVar.k6(oVar);
    }
}
