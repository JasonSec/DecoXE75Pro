package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.j;
import ol.g;
import org.reactivestreams.p;

public final class w<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final g<? super T> f88851c;

    /* renamed from: d  reason: collision with root package name */
    final g<? super Throwable> f88852d;

    /* renamed from: e  reason: collision with root package name */
    final ol.a f88853e;

    /* renamed from: f  reason: collision with root package name */
    final ol.a f88854f;

    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final g<? super T> f88855f;

        /* renamed from: g  reason: collision with root package name */
        final g<? super Throwable> f88856g;

        /* renamed from: h  reason: collision with root package name */
        final ol.a f88857h;

        /* renamed from: i  reason: collision with root package name */
        final ol.a f88858i;

        a(pl.a<? super T> aVar, g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar2, ol.a aVar3) {
            super(aVar);
            this.f88855f = gVar;
            this.f88856g = gVar2;
            this.f88857h = aVar2;
            this.f88858i = aVar3;
        }

        public void onComplete() {
            if (!this.f90290d) {
                try {
                    this.f88857h.run();
                    this.f90290d = true;
                    this.f90287a.onComplete();
                    try {
                        this.f88858i.run();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.plugins.a.Y(th2);
                    }
                } catch (Throwable th3) {
                    d(th3);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f90290d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            boolean z10 = true;
            this.f90290d = true;
            try {
                this.f88856g.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f90287a.onError(new CompositeException(th2, th3));
                z10 = false;
            }
            if (z10) {
                this.f90287a.onError(th2);
            }
            try {
                this.f88858i.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                io.reactivex.plugins.a.Y(th4);
            }
        }

        public void onNext(T t10) {
            if (!this.f90290d) {
                if (this.f90291e != 0) {
                    this.f90287a.onNext(null);
                    return;
                }
                try {
                    this.f88855f.accept(t10);
                    this.f90287a.onNext(t10);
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
                this.f88855f.accept(t10);
                return this.f90287a.p(t10);
            } catch (Throwable th2) {
                d(th2);
                return false;
            }
        }

        @Nullable
        public T poll() throws Exception {
            try {
                T poll = this.f90289c.poll();
                if (poll != null) {
                    try {
                        this.f88855f.accept(poll);
                    } catch (Throwable th2) {
                        throw new CompositeException(th, th2);
                    }
                } else {
                    if (this.f90291e == 1) {
                        this.f88857h.run();
                    }
                    return poll;
                }
                this.f88858i.run();
                return poll;
            } catch (Throwable th3) {
                throw new CompositeException(th, th3);
            }
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final g<? super T> f88859f;

        /* renamed from: g  reason: collision with root package name */
        final g<? super Throwable> f88860g;

        /* renamed from: h  reason: collision with root package name */
        final ol.a f88861h;

        /* renamed from: i  reason: collision with root package name */
        final ol.a f88862i;

        b(p<? super T> pVar, g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2) {
            super(pVar);
            this.f88859f = gVar;
            this.f88860g = gVar2;
            this.f88861h = aVar;
            this.f88862i = aVar2;
        }

        public void onComplete() {
            if (!this.f90295d) {
                try {
                    this.f88861h.run();
                    this.f90295d = true;
                    this.f90292a.onComplete();
                    try {
                        this.f88862i.run();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.plugins.a.Y(th2);
                    }
                } catch (Throwable th3) {
                    d(th3);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f90295d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            boolean z10 = true;
            this.f90295d = true;
            try {
                this.f88860g.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f90292a.onError(new CompositeException(th2, th3));
                z10 = false;
            }
            if (z10) {
                this.f90292a.onError(th2);
            }
            try {
                this.f88862i.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                io.reactivex.plugins.a.Y(th4);
            }
        }

        public void onNext(T t10) {
            if (!this.f90295d) {
                if (this.f90296e != 0) {
                    this.f90292a.onNext(null);
                    return;
                }
                try {
                    this.f88859f.accept(t10);
                    this.f90292a.onNext(t10);
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        @Nullable
        public T poll() throws Exception {
            try {
                T poll = this.f90294c.poll();
                if (poll != null) {
                    try {
                        this.f88859f.accept(poll);
                    } catch (Throwable th2) {
                        throw new CompositeException(th, th2);
                    }
                } else {
                    if (this.f90296e == 1) {
                        this.f88861h.run();
                    }
                    return poll;
                }
                this.f88862i.run();
                return poll;
            } catch (Throwable th3) {
                throw new CompositeException(th, th3);
            }
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public w(j<T> jVar, g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2) {
        super(jVar);
        this.f88851c = gVar;
        this.f88852d = gVar2;
        this.f88853e = aVar;
        this.f88854f = aVar2;
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [io.reactivex.o] */
    /* JADX WARNING: type inference failed for: r1v2, types: [io.reactivex.internal.operators.flowable.w$b] */
    /* JADX WARNING: type inference failed for: r1v3, types: [io.reactivex.internal.operators.flowable.w$a] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super T> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof pl.a
            if (r0 == 0) goto L_0x0018
            io.reactivex.j<T> r0 = r8.f88548b
            io.reactivex.internal.operators.flowable.w$a r7 = new io.reactivex.internal.operators.flowable.w$a
            r2 = r9
            pl.a r2 = (pl.a) r2
            ol.g<? super T> r3 = r8.f88851c
            ol.g<? super java.lang.Throwable> r4 = r8.f88852d
            ol.a r5 = r8.f88853e
            ol.a r6 = r8.f88854f
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0029
        L_0x0018:
            io.reactivex.j<T> r0 = r8.f88548b
            io.reactivex.internal.operators.flowable.w$b r7 = new io.reactivex.internal.operators.flowable.w$b
            ol.g<? super T> r3 = r8.f88851c
            ol.g<? super java.lang.Throwable> r4 = r8.f88852d
            ol.a r5 = r8.f88853e
            ol.a r6 = r8.f88854f
            r1 = r7
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6)
        L_0x0029:
            r0.k6(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.w.l6(org.reactivestreams.p):void");
    }
}
