package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class b<T> extends io.reactivex.parallel.a<T> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89915a;

    /* renamed from: b  reason: collision with root package name */
    final g<? super T> f89916b;

    /* renamed from: c  reason: collision with root package name */
    final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89917c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f89918a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.reactivex.parallel.ParallelFailureHandling[] r0 = io.reactivex.parallel.ParallelFailureHandling.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f89918a = r0
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.RETRY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f89918a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.SKIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f89918a     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.STOP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.b.a.<clinit>():void");
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.b$b  reason: collision with other inner class name */
    static final class C0556b<T> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final pl.a<? super T> f89919a;

        /* renamed from: b  reason: collision with root package name */
        final g<? super T> f89920b;

        /* renamed from: c  reason: collision with root package name */
        final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89921c;

        /* renamed from: d  reason: collision with root package name */
        q f89922d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89923e;

        C0556b(pl.a<? super T> aVar, g<? super T> gVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f89919a = aVar;
            this.f89920b = gVar;
            this.f89921c = cVar;
        }

        public void cancel() {
            this.f89922d.cancel();
        }

        public void onComplete() {
            if (!this.f89923e) {
                this.f89923e = true;
                this.f89919a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89923e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89923e = true;
            this.f89919a.onError(th2);
        }

        public void onNext(T t10) {
            if (!p(t10) && !this.f89923e) {
                this.f89922d.request(1);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89922d, qVar)) {
                this.f89922d = qVar;
                this.f89919a.onSubscribe(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f89923e
                r1 = 0
                if (r0 == 0) goto L_0x0006
                return r1
            L_0x0006:
                r2 = 0
            L_0x0008:
                ol.g<? super T> r0 = r9.f89920b     // Catch:{ all -> 0x0014 }
                r0.accept(r10)     // Catch:{ all -> 0x0014 }
                pl.a<? super T> r0 = r9.f89919a
                boolean r10 = r0.p(r10)
                return r10
            L_0x0014:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                r4 = 1
                r5 = 2
                ol.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f89921c     // Catch:{ all -> 0x0049 }
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0049 }
                java.lang.Object r6 = r6.apply(r7, r0)     // Catch:{ all -> 0x0049 }
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.a.g(r6, r7)     // Catch:{ all -> 0x0049 }
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch:{ all -> 0x0049 }
                int[] r7 = io.reactivex.internal.operators.parallel.b.a.f89918a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r4) goto L_0x0008
                if (r6 == r5) goto L_0x0048
                r10 = 3
                r9.cancel()
                if (r6 == r10) goto L_0x0045
                r9.onError(r0)
                return r1
            L_0x0045:
                r9.onComplete()
            L_0x0048:
                return r1
            L_0x0049:
                r10 = move-exception
                io.reactivex.exceptions.a.b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r0
                r3[r4] = r10
                r2.<init>((java.lang.Throwable[]) r3)
                r9.onError(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.b.C0556b.p(java.lang.Object):boolean");
        }

        public void request(long j10) {
            this.f89922d.request(j10);
        }
    }

    static final class c<T> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f89924a;

        /* renamed from: b  reason: collision with root package name */
        final g<? super T> f89925b;

        /* renamed from: c  reason: collision with root package name */
        final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89926c;

        /* renamed from: d  reason: collision with root package name */
        q f89927d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89928e;

        c(p<? super T> pVar, g<? super T> gVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f89924a = pVar;
            this.f89925b = gVar;
            this.f89926c = cVar;
        }

        public void cancel() {
            this.f89927d.cancel();
        }

        public void onComplete() {
            if (!this.f89928e) {
                this.f89928e = true;
                this.f89924a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89928e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89928e = true;
            this.f89924a.onError(th2);
        }

        public void onNext(T t10) {
            if (!p(t10)) {
                this.f89927d.request(1);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89927d, qVar)) {
                this.f89927d = qVar;
                this.f89924a.onSubscribe(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x003a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f89928e
                r1 = 0
                if (r0 == 0) goto L_0x0006
                return r1
            L_0x0006:
                r2 = 0
            L_0x0008:
                r0 = 1
                ol.g<? super T> r4 = r9.f89925b     // Catch:{ all -> 0x0014 }
                r4.accept(r10)     // Catch:{ all -> 0x0014 }
                org.reactivestreams.p<? super T> r1 = r9.f89924a
                r1.onNext(r10)
                return r0
            L_0x0014:
                r4 = move-exception
                io.reactivex.exceptions.a.b(r4)
                r5 = 2
                ol.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f89926c     // Catch:{ all -> 0x0048 }
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0048 }
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch:{ all -> 0x0048 }
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.a.g(r6, r7)     // Catch:{ all -> 0x0048 }
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch:{ all -> 0x0048 }
                int[] r7 = io.reactivex.internal.operators.parallel.b.a.f89918a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L_0x0008
                if (r6 == r5) goto L_0x0047
                r10 = 3
                r9.cancel()
                if (r6 == r10) goto L_0x0044
                r9.onError(r4)
                return r1
            L_0x0044:
                r9.onComplete()
            L_0x0047:
                return r1
            L_0x0048:
                r10 = move-exception
                io.reactivex.exceptions.a.b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>((java.lang.Throwable[]) r3)
                r9.onError(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.b.c.p(java.lang.Object):boolean");
        }

        public void request(long j10) {
            this.f89927d.request(j10);
        }
    }

    public b(io.reactivex.parallel.a<T> aVar, g<? super T> gVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        this.f89915a = aVar;
        this.f89916b = gVar;
        this.f89917c = cVar;
    }

    public int F() {
        return this.f89915a.F();
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pl.a aVar = pVarArr[i10];
                if (aVar instanceof pl.a) {
                    pVarArr2[i10] = new C0556b(aVar, this.f89916b, this.f89917c);
                } else {
                    pVarArr2[i10] = new c(aVar, this.f89916b, this.f89917c);
                }
            }
            this.f89915a.Q(pVarArr2);
        }
    }
}
