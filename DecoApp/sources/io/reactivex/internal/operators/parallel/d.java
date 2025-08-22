package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class d<T> extends io.reactivex.parallel.a<T> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89936a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89937b;

    /* renamed from: c  reason: collision with root package name */
    final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89938c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f89939a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.reactivex.parallel.ParallelFailureHandling[] r0 = io.reactivex.parallel.ParallelFailureHandling.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f89939a = r0
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.RETRY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f89939a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.SKIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f89939a     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.STOP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.d.a.<clinit>():void");
        }
    }

    static abstract class b<T> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final r<? super T> f89940a;

        /* renamed from: b  reason: collision with root package name */
        final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89941b;

        /* renamed from: c  reason: collision with root package name */
        q f89942c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89943d;

        b(r<? super T> rVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f89940a = rVar;
            this.f89941b = cVar;
        }

        public final void cancel() {
            this.f89942c.cancel();
        }

        public final void onNext(T t10) {
            if (!p(t10) && !this.f89943d) {
                this.f89942c.request(1);
            }
        }

        public final void request(long j10) {
            this.f89942c.request(j10);
        }
    }

    static final class c<T> extends b<T> {

        /* renamed from: e  reason: collision with root package name */
        final pl.a<? super T> f89944e;

        c(pl.a<? super T> aVar, r<? super T> rVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            super(rVar, cVar);
            this.f89944e = aVar;
        }

        public void onComplete() {
            if (!this.f89943d) {
                this.f89943d = true;
                this.f89944e.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89943d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89943d = true;
            this.f89944e.onError(th2);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89942c, qVar)) {
                this.f89942c = qVar;
                this.f89944e.onSubscribe(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0040  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f89943d
                r1 = 0
                if (r0 != 0) goto L_0x0063
                r2 = 0
            L_0x0007:
                r0 = 1
                ol.r<? super T> r4 = r9.f89940a     // Catch:{ all -> 0x001a }
                boolean r2 = r4.test(r10)     // Catch:{ all -> 0x001a }
                if (r2 == 0) goto L_0x0019
                pl.a<? super T> r2 = r9.f89944e
                boolean r10 = r2.p(r10)
                if (r10 == 0) goto L_0x0019
                r1 = r0
            L_0x0019:
                return r1
            L_0x001a:
                r4 = move-exception
                io.reactivex.exceptions.a.b(r4)
                r5 = 2
                ol.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f89941b     // Catch:{ all -> 0x004e }
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x004e }
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch:{ all -> 0x004e }
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.a.g(r6, r7)     // Catch:{ all -> 0x004e }
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch:{ all -> 0x004e }
                int[] r7 = io.reactivex.internal.operators.parallel.d.a.f89939a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L_0x0007
                if (r6 == r5) goto L_0x004d
                r10 = 3
                r9.cancel()
                if (r6 == r10) goto L_0x004a
                r9.onError(r4)
                return r1
            L_0x004a:
                r9.onComplete()
            L_0x004d:
                return r1
            L_0x004e:
                r10 = move-exception
                io.reactivex.exceptions.a.b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>((java.lang.Throwable[]) r3)
                r9.onError(r2)
            L_0x0063:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.d.c.p(java.lang.Object):boolean");
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.d$d  reason: collision with other inner class name */
    static final class C0558d<T> extends b<T> {

        /* renamed from: e  reason: collision with root package name */
        final p<? super T> f89945e;

        C0558d(p<? super T> pVar, r<? super T> rVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            super(rVar, cVar);
            this.f89945e = pVar;
        }

        public void onComplete() {
            if (!this.f89943d) {
                this.f89943d = true;
                this.f89945e.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89943d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89943d = true;
            this.f89945e.onError(th2);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89942c, qVar)) {
                this.f89942c = qVar;
                this.f89945e.onSubscribe(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f89943d
                r1 = 0
                if (r0 != 0) goto L_0x0060
                r2 = 0
            L_0x0007:
                r0 = 1
                ol.r<? super T> r4 = r9.f89940a     // Catch:{ all -> 0x0017 }
                boolean r2 = r4.test(r10)     // Catch:{ all -> 0x0017 }
                if (r2 == 0) goto L_0x0016
                org.reactivestreams.p<? super T> r1 = r9.f89945e
                r1.onNext(r10)
                return r0
            L_0x0016:
                return r1
            L_0x0017:
                r4 = move-exception
                io.reactivex.exceptions.a.b(r4)
                r5 = 2
                ol.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f89941b     // Catch:{ all -> 0x004b }
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x004b }
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch:{ all -> 0x004b }
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.a.g(r6, r7)     // Catch:{ all -> 0x004b }
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch:{ all -> 0x004b }
                int[] r7 = io.reactivex.internal.operators.parallel.d.a.f89939a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L_0x0007
                if (r6 == r5) goto L_0x004a
                r10 = 3
                r9.cancel()
                if (r6 == r10) goto L_0x0047
                r9.onError(r4)
                return r1
            L_0x0047:
                r9.onComplete()
            L_0x004a:
                return r1
            L_0x004b:
                r10 = move-exception
                io.reactivex.exceptions.a.b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>((java.lang.Throwable[]) r3)
                r9.onError(r2)
            L_0x0060:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.d.C0558d.p(java.lang.Object):boolean");
        }
    }

    public d(io.reactivex.parallel.a<T> aVar, r<? super T> rVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        this.f89936a = aVar;
        this.f89937b = rVar;
        this.f89938c = cVar;
    }

    public int F() {
        return this.f89936a.F();
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pl.a aVar = pVarArr[i10];
                if (aVar instanceof pl.a) {
                    pVarArr2[i10] = new c(aVar, this.f89937b, this.f89938c);
                } else {
                    pVarArr2[i10] = new C0558d(aVar, this.f89937b, this.f89938c);
                }
            }
            this.f89936a.Q(pVarArr2);
        }
    }
}
