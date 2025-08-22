package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.j;
import ol.d;
import ol.o;
import org.reactivestreams.p;

public final class u<T, K> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, K> f88828c;

    /* renamed from: d  reason: collision with root package name */
    final d<? super K, ? super K> f88829d;

    static final class a<T, K> extends io.reactivex.internal.subscribers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final o<? super T, K> f88830f;

        /* renamed from: g  reason: collision with root package name */
        final d<? super K, ? super K> f88831g;

        /* renamed from: h  reason: collision with root package name */
        K f88832h;

        /* renamed from: i  reason: collision with root package name */
        boolean f88833i;

        a(pl.a<? super T> aVar, o<? super T, K> oVar, d<? super K, ? super K> dVar) {
            super(aVar);
            this.f88830f = oVar;
            this.f88831g = dVar;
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
                return this.f90287a.p(t10);
            }
            try {
                K apply = this.f88830f.apply(t10);
                if (this.f88833i) {
                    boolean a10 = this.f88831g.a(this.f88832h, apply);
                    this.f88832h = apply;
                    if (a10) {
                        return false;
                    }
                } else {
                    this.f88833i = true;
                    this.f88832h = apply;
                }
                this.f90287a.onNext(t10);
                return true;
            } catch (Throwable th2) {
                d(th2);
                return true;
            }
        }

        @Nullable
        public T poll() throws Exception {
            while (true) {
                T poll = this.f90289c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f88830f.apply(poll);
                if (!this.f88833i) {
                    this.f88833i = true;
                    this.f88832h = apply;
                    return poll;
                }
                boolean a10 = this.f88831g.a(this.f88832h, apply);
                this.f88832h = apply;
                if (!a10) {
                    return poll;
                }
                if (this.f90291e != 1) {
                    this.f90288b.request(1);
                }
            }
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    static final class b<T, K> extends io.reactivex.internal.subscribers.b<T, T> implements pl.a<T> {

        /* renamed from: f  reason: collision with root package name */
        final o<? super T, K> f88834f;

        /* renamed from: g  reason: collision with root package name */
        final d<? super K, ? super K> f88835g;

        /* renamed from: h  reason: collision with root package name */
        K f88836h;

        /* renamed from: i  reason: collision with root package name */
        boolean f88837i;

        b(p<? super T> pVar, o<? super T, K> oVar, d<? super K, ? super K> dVar) {
            super(pVar);
            this.f88834f = oVar;
            this.f88835g = dVar;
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
            if (this.f90296e == 0) {
                try {
                    K apply = this.f88834f.apply(t10);
                    if (this.f88837i) {
                        boolean a10 = this.f88835g.a(this.f88836h, apply);
                        this.f88836h = apply;
                        if (a10) {
                            return false;
                        }
                    } else {
                        this.f88837i = true;
                        this.f88836h = apply;
                    }
                } catch (Throwable th2) {
                    d(th2);
                    return true;
                }
            }
            this.f90292a.onNext(t10);
            return true;
        }

        @Nullable
        public T poll() throws Exception {
            while (true) {
                T poll = this.f90294c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f88834f.apply(poll);
                if (!this.f88837i) {
                    this.f88837i = true;
                    this.f88836h = apply;
                    return poll;
                }
                boolean a10 = this.f88835g.a(this.f88836h, apply);
                this.f88836h = apply;
                if (!a10) {
                    return poll;
                }
                if (this.f90296e != 1) {
                    this.f90293b.request(1);
                }
            }
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public u(j<T> jVar, o<? super T, K> oVar, d<? super K, ? super K> dVar) {
        super(jVar);
        this.f88828c = oVar;
        this.f88829d = dVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        io.reactivex.o oVar;
        j<T> jVar;
        if (pVar instanceof pl.a) {
            jVar = this.f88548b;
            oVar = new a((pl.a) pVar, this.f88828c, this.f88829d);
        } else {
            jVar = this.f88548b;
            oVar = new b(pVar, this.f88828c, this.f88829d);
        }
        jVar.k6(oVar);
    }
}
