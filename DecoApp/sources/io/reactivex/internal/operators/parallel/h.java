package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class h<T, R> extends io.reactivex.parallel.a<R> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89962a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends R> f89963b;

    /* renamed from: c  reason: collision with root package name */
    final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89964c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f89965a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.reactivex.parallel.ParallelFailureHandling[] r0 = io.reactivex.parallel.ParallelFailureHandling.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f89965a = r0
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.RETRY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f89965a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.SKIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f89965a     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.reactivex.parallel.ParallelFailureHandling r1 = io.reactivex.parallel.ParallelFailureHandling.STOP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.h.a.<clinit>():void");
        }
    }

    static final class b<T, R> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final pl.a<? super R> f89966a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends R> f89967b;

        /* renamed from: c  reason: collision with root package name */
        final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89968c;

        /* renamed from: d  reason: collision with root package name */
        q f89969d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89970e;

        b(pl.a<? super R> aVar, o<? super T, ? extends R> oVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f89966a = aVar;
            this.f89967b = oVar;
            this.f89968c = cVar;
        }

        public void cancel() {
            this.f89969d.cancel();
        }

        public void onComplete() {
            if (!this.f89970e) {
                this.f89970e = true;
                this.f89966a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89970e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89970e = true;
            this.f89966a.onError(th2);
        }

        public void onNext(T t10) {
            if (!p(t10) && !this.f89970e) {
                this.f89969d.request(1);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89969d, qVar)) {
                this.f89969d = qVar;
                this.f89966a.onSubscribe(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0042  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f89970e
                r1 = 0
                if (r0 == 0) goto L_0x0006
                return r1
            L_0x0006:
                r2 = 0
            L_0x0008:
                ol.o<? super T, ? extends R> r0 = r9.f89967b     // Catch:{ all -> 0x001b }
                java.lang.Object r0 = r0.apply(r10)     // Catch:{ all -> 0x001b }
                java.lang.String r4 = "The mapper returned a null value"
                java.lang.Object r10 = io.reactivex.internal.functions.a.g(r0, r4)     // Catch:{ all -> 0x001b }
                pl.a<? super R> r0 = r9.f89966a
                boolean r10 = r0.p(r10)
                return r10
            L_0x001b:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                r4 = 1
                r5 = 2
                ol.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f89968c     // Catch:{ all -> 0x0050 }
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0050 }
                java.lang.Object r6 = r6.apply(r7, r0)     // Catch:{ all -> 0x0050 }
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.a.g(r6, r7)     // Catch:{ all -> 0x0050 }
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch:{ all -> 0x0050 }
                int[] r7 = io.reactivex.internal.operators.parallel.h.a.f89965a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r4) goto L_0x0008
                if (r6 == r5) goto L_0x004f
                r10 = 3
                r9.cancel()
                if (r6 == r10) goto L_0x004c
                r9.onError(r0)
                return r1
            L_0x004c:
                r9.onComplete()
            L_0x004f:
                return r1
            L_0x0050:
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.h.b.p(java.lang.Object):boolean");
        }

        public void request(long j10) {
            this.f89969d.request(j10);
        }
    }

    static final class c<T, R> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super R> f89971a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends R> f89972b;

        /* renamed from: c  reason: collision with root package name */
        final ol.c<? super Long, ? super Throwable, ParallelFailureHandling> f89973c;

        /* renamed from: d  reason: collision with root package name */
        q f89974d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89975e;

        c(p<? super R> pVar, o<? super T, ? extends R> oVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f89971a = pVar;
            this.f89972b = oVar;
            this.f89973c = cVar;
        }

        public void cancel() {
            this.f89974d.cancel();
        }

        public void onComplete() {
            if (!this.f89975e) {
                this.f89975e = true;
                this.f89971a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89975e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89975e = true;
            this.f89971a.onError(th2);
        }

        public void onNext(T t10) {
            if (!p(t10) && !this.f89975e) {
                this.f89974d.request(1);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89974d, qVar)) {
                this.f89974d = qVar;
                this.f89971a.onSubscribe(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f89975e
                r1 = 0
                if (r0 == 0) goto L_0x0006
                return r1
            L_0x0006:
                r2 = 0
            L_0x0008:
                r0 = 1
                ol.o<? super T, ? extends R> r4 = r9.f89972b     // Catch:{ all -> 0x001b }
                java.lang.Object r4 = r4.apply(r10)     // Catch:{ all -> 0x001b }
                java.lang.String r5 = "The mapper returned a null value"
                java.lang.Object r10 = io.reactivex.internal.functions.a.g(r4, r5)     // Catch:{ all -> 0x001b }
                org.reactivestreams.p<? super R> r1 = r9.f89971a
                r1.onNext(r10)
                return r0
            L_0x001b:
                r4 = move-exception
                io.reactivex.exceptions.a.b(r4)
                r5 = 2
                ol.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f89973c     // Catch:{ all -> 0x004f }
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x004f }
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch:{ all -> 0x004f }
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.a.g(r6, r7)     // Catch:{ all -> 0x004f }
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch:{ all -> 0x004f }
                int[] r7 = io.reactivex.internal.operators.parallel.h.a.f89965a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L_0x0008
                if (r6 == r5) goto L_0x004e
                r10 = 3
                r9.cancel()
                if (r6 == r10) goto L_0x004b
                r9.onError(r4)
                return r1
            L_0x004b:
                r9.onComplete()
            L_0x004e:
                return r1
            L_0x004f:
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.h.c.p(java.lang.Object):boolean");
        }

        public void request(long j10) {
            this.f89974d.request(j10);
        }
    }

    public h(io.reactivex.parallel.a<T> aVar, o<? super T, ? extends R> oVar, ol.c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        this.f89962a = aVar;
        this.f89963b = oVar;
        this.f89964c = cVar;
    }

    public int F() {
        return this.f89962a.F();
    }

    public void Q(p<? super R>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pl.a aVar = pVarArr[i10];
                if (aVar instanceof pl.a) {
                    pVarArr2[i10] = new b(aVar, this.f89963b, this.f89964c);
                } else {
                    pVarArr2[i10] = new c(aVar, this.f89963b, this.f89964c);
                }
            }
            this.f89962a.Q(pVarArr2);
        }
    }
}
