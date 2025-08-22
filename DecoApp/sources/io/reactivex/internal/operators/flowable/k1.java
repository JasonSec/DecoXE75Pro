package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.e;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class k1<T> extends a<T, j<T>> {

    /* renamed from: c  reason: collision with root package name */
    final long f88715c;

    /* renamed from: d  reason: collision with root package name */
    final long f88716d;

    /* renamed from: e  reason: collision with root package name */
    final TimeUnit f88717e;

    /* renamed from: f  reason: collision with root package name */
    final h0 f88718f;

    /* renamed from: g  reason: collision with root package name */
    final long f88719g;

    /* renamed from: h  reason: collision with root package name */
    final int f88720h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f88721i;

    static final class a<T> extends h<T, Object, j<T>> implements q {
        q E3;
        volatile boolean E4;
        UnicastProcessor<T> M3;
        final SequentialDisposable M4 = new SequentialDisposable();
        final h0.c O2;
        long V2;

        /* renamed from: b2  reason: collision with root package name */
        final long f88722b2;

        /* renamed from: i2  reason: collision with root package name */
        final TimeUnit f88723i2;

        /* renamed from: v2  reason: collision with root package name */
        final h0 f88724v2;

        /* renamed from: w2  reason: collision with root package name */
        final int f88725w2;

        /* renamed from: w3  reason: collision with root package name */
        long f88726w3;

        /* renamed from: x2  reason: collision with root package name */
        final boolean f88727x2;

        /* renamed from: y2  reason: collision with root package name */
        final long f88728y2;

        /* renamed from: io.reactivex.internal.operators.flowable.k1$a$a  reason: collision with other inner class name */
        static final class C0549a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final long f88729a;

            /* renamed from: b  reason: collision with root package name */
            final a<?> f88730b;

            C0549a(long j10, a<?> aVar) {
                this.f88729a = j10;
                this.f88730b = aVar;
            }

            public void run() {
                a<?> aVar = this.f88730b;
                if (!aVar.f90306x1) {
                    aVar.f90305v1.offer(this);
                } else {
                    aVar.E4 = true;
                }
                if (aVar.g()) {
                    aVar.q();
                }
            }
        }

        a(p<? super j<T>> pVar, long j10, TimeUnit timeUnit, h0 h0Var, int i10, long j11, boolean z10) {
            super(pVar, new MpscLinkedQueue());
            this.f88722b2 = j10;
            this.f88723i2 = timeUnit;
            this.f88724v2 = h0Var;
            this.f88725w2 = i10;
            this.f88728y2 = j11;
            this.f88727x2 = z10;
            this.O2 = z10 ? h0Var.createWorker() : null;
        }

        public void cancel() {
            this.f90306x1 = true;
        }

        public void o() {
            this.M4.dispose();
            h0.c cVar = this.O2;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        public void onComplete() {
            this.f90307y1 = true;
            if (g()) {
                q();
            }
            this.f90304i1.onComplete();
        }

        public void onError(Throwable th2) {
            this.V1 = th2;
            this.f90307y1 = true;
            if (g()) {
                q();
            }
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.E4) {
                if (c()) {
                    UnicastProcessor<T> unicastProcessor = this.M3;
                    unicastProcessor.onNext(t10);
                    long j10 = this.V2 + 1;
                    if (j10 >= this.f88728y2) {
                        this.f88726w3++;
                        this.V2 = 0;
                        unicastProcessor.onComplete();
                        long d10 = d();
                        if (d10 != 0) {
                            UnicastProcessor<T> U8 = UnicastProcessor.U8(this.f88725w2);
                            this.M3 = U8;
                            this.f90304i1.onNext(U8);
                            if (d10 != Long.MAX_VALUE) {
                                b(1);
                            }
                            if (this.f88727x2) {
                                ((io.reactivex.disposables.b) this.M4.get()).dispose();
                                h0.c cVar = this.O2;
                                C0549a aVar = new C0549a(this.f88726w3, this);
                                long j11 = this.f88722b2;
                                this.M4.replace(cVar.schedulePeriodically(aVar, j11, j11, this.f88723i2));
                            }
                        } else {
                            this.M3 = null;
                            this.E3.cancel();
                            this.f90304i1.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                            o();
                            return;
                        }
                    } else {
                        this.V2 = j10;
                    }
                    if (f(-1) == 0) {
                        return;
                    }
                } else {
                    this.f90305v1.offer(NotificationLite.next(t10));
                    if (!g()) {
                        return;
                    }
                }
                q();
            }
        }

        public void onSubscribe(q qVar) {
            io.reactivex.disposables.b bVar;
            if (SubscriptionHelper.validate(this.E3, qVar)) {
                this.E3 = qVar;
                p<? super V> pVar = this.f90304i1;
                pVar.onSubscribe(this);
                if (!this.f90306x1) {
                    UnicastProcessor<T> U8 = UnicastProcessor.U8(this.f88725w2);
                    this.M3 = U8;
                    long d10 = d();
                    if (d10 != 0) {
                        pVar.onNext(U8);
                        if (d10 != Long.MAX_VALUE) {
                            b(1);
                        }
                        C0549a aVar = new C0549a(this.f88726w3, this);
                        if (this.f88727x2) {
                            h0.c cVar = this.O2;
                            long j10 = this.f88722b2;
                            bVar = cVar.schedulePeriodically(aVar, j10, j10, this.f88723i2);
                        } else {
                            h0 h0Var = this.f88724v2;
                            long j11 = this.f88722b2;
                            bVar = h0Var.schedulePeriodicallyDirect(aVar, j11, j11, this.f88723i2);
                        }
                        if (this.M4.replace(bVar)) {
                            qVar.request(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    this.f90306x1 = true;
                    qVar.cancel();
                    pVar.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                }
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
            r0.M3 = null;
            r1.clear();
            r1 = r0.V1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
            if (r1 == null) goto L_0x003a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0036, code lost:
            r3.onError(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
            r3.onComplete();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x003d, code lost:
            o();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0040, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void q() {
            /*
                r16 = this;
                r0 = r16
                pl.n<U> r1 = r0.f90305v1
                org.reactivestreams.p<? super V> r2 = r0.f90304i1
                io.reactivex.processors.UnicastProcessor<T> r3 = r0.M3
                r5 = 1
            L_0x0009:
                boolean r6 = r0.E4
                if (r6 == 0) goto L_0x0019
                org.reactivestreams.q r2 = r0.E3
                r2.cancel()
                r1.clear()
            L_0x0015:
                r16.o()
                return
            L_0x0019:
                boolean r6 = r0.f90307y1
                java.lang.Object r7 = r1.poll()
                if (r7 != 0) goto L_0x0023
                r8 = 1
                goto L_0x0024
            L_0x0023:
                r8 = 0
            L_0x0024:
                boolean r9 = r7 instanceof io.reactivex.internal.operators.flowable.k1.a.C0549a
                r10 = 0
                if (r6 == 0) goto L_0x0041
                if (r8 != 0) goto L_0x002d
                if (r9 == 0) goto L_0x0041
            L_0x002d:
                r0.M3 = r10
                r1.clear()
                java.lang.Throwable r1 = r0.V1
                if (r1 == 0) goto L_0x003a
                r3.onError(r1)
                goto L_0x003d
            L_0x003a:
                r3.onComplete()
            L_0x003d:
                r16.o()
                return
            L_0x0041:
                if (r8 == 0) goto L_0x004b
                int r5 = -r5
                int r5 = r0.f(r5)
                if (r5 != 0) goto L_0x0009
                return
            L_0x004b:
                r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r13 = 0
                r8 = r5
                if (r9 == 0) goto L_0x00a0
                io.reactivex.internal.operators.flowable.k1$a$a r7 = (io.reactivex.internal.operators.flowable.k1.a.C0549a) r7
                boolean r9 = r0.f88727x2
                if (r9 == 0) goto L_0x0066
                long r4 = r0.f88726w3
                long r6 = r7.f88729a
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 != 0) goto L_0x0064
                goto L_0x0066
            L_0x0064:
                r5 = r8
                goto L_0x0009
            L_0x0066:
                r3.onComplete()
                r0.V2 = r13
                int r3 = r0.f88725w2
                io.reactivex.processors.UnicastProcessor r3 = io.reactivex.processors.UnicastProcessor.U8(r3)
                r0.M3 = r3
                long r4 = r16.d()
                int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
                if (r6 == 0) goto L_0x0088
                r2.onNext(r3)
                int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
                if (r4 == 0) goto L_0x0064
                r4 = 1
                r0.b(r4)
                goto L_0x0064
            L_0x0088:
                r0.M3 = r10
                pl.n<U> r1 = r0.f90305v1
                r1.clear()
                org.reactivestreams.q r1 = r0.E3
                r1.cancel()
                io.reactivex.exceptions.MissingBackpressureException r1 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r3 = "Could not deliver first window due to lack of requests."
                r1.<init>(r3)
                r2.onError(r1)
                goto L_0x0015
            L_0x00a0:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.getValue(r7)
                r3.onNext(r4)
                long r4 = r0.V2
                r6 = 1
                long r4 = r4 + r6
                long r9 = r0.f88728y2
                int r9 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r9 < 0) goto L_0x0119
                long r4 = r0.f88726w3
                long r4 = r4 + r6
                r0.f88726w3 = r4
                r0.V2 = r13
                r3.onComplete()
                long r3 = r16.d()
                int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
                if (r5 == 0) goto L_0x0103
                int r5 = r0.f88725w2
                io.reactivex.processors.UnicastProcessor r5 = io.reactivex.processors.UnicastProcessor.U8(r5)
                r0.M3 = r5
                org.reactivestreams.p<? super V> r6 = r0.f90304i1
                r6.onNext(r5)
                int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r3 == 0) goto L_0x00da
                r3 = 1
                r0.b(r3)
            L_0x00da:
                boolean r3 = r0.f88727x2
                if (r3 == 0) goto L_0x0100
                io.reactivex.internal.disposables.SequentialDisposable r3 = r0.M4
                java.lang.Object r3 = r3.get()
                io.reactivex.disposables.b r3 = (io.reactivex.disposables.b) r3
                r3.dispose()
                io.reactivex.h0$c r9 = r0.O2
                io.reactivex.internal.operators.flowable.k1$a$a r10 = new io.reactivex.internal.operators.flowable.k1$a$a
                long r3 = r0.f88726w3
                r10.<init>(r3, r0)
                long r13 = r0.f88722b2
                java.util.concurrent.TimeUnit r15 = r0.f88723i2
                r11 = r13
                io.reactivex.disposables.b r3 = r9.schedulePeriodically(r10, r11, r13, r15)
                io.reactivex.internal.disposables.SequentialDisposable r4 = r0.M4
                r4.replace(r3)
            L_0x0100:
                r3 = r5
                goto L_0x0064
            L_0x0103:
                r3 = 0
                r0.M3 = r3
                org.reactivestreams.q r1 = r0.E3
                r1.cancel()
                org.reactivestreams.p<? super V> r1 = r0.f90304i1
                io.reactivex.exceptions.MissingBackpressureException r2 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r3 = "Could not deliver window due to lack of requests"
                r2.<init>(r3)
                r1.onError(r2)
                goto L_0x0015
            L_0x0119:
                r0.V2 = r4
                goto L_0x0064
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.k1.a.q():void");
        }

        public void request(long j10) {
            l(j10);
        }
    }

    static final class b<T> extends h<T, Object, j<T>> implements o<T>, q, Runnable {

        /* renamed from: w3  reason: collision with root package name */
        static final Object f88731w3 = new Object();
        final SequentialDisposable O2 = new SequentialDisposable();
        volatile boolean V2;

        /* renamed from: b2  reason: collision with root package name */
        final long f88732b2;

        /* renamed from: i2  reason: collision with root package name */
        final TimeUnit f88733i2;

        /* renamed from: v2  reason: collision with root package name */
        final h0 f88734v2;

        /* renamed from: w2  reason: collision with root package name */
        final int f88735w2;

        /* renamed from: x2  reason: collision with root package name */
        q f88736x2;

        /* renamed from: y2  reason: collision with root package name */
        UnicastProcessor<T> f88737y2;

        b(p<? super j<T>> pVar, long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
            super(pVar, new MpscLinkedQueue());
            this.f88732b2 = j10;
            this.f88733i2 = timeUnit;
            this.f88734v2 = h0Var;
            this.f88735w2 = i10;
        }

        public void cancel() {
            this.f90306x1 = true;
        }

        /* access modifiers changed from: package-private */
        public void m() {
            n<U> nVar = this.f90305v1;
            p<? super V> pVar = this.f90304i1;
            UnicastProcessor<T> unicastProcessor = this.f88737y2;
            int i10 = 1;
            while (true) {
                boolean z10 = this.V2;
                boolean z11 = this.f90307y1;
                U poll = nVar.poll();
                if (!z11 || !(poll == null || poll == f88731w3)) {
                    if (poll == null) {
                        i10 = f(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else if (poll == f88731w3) {
                        unicastProcessor.onComplete();
                        if (!z10) {
                            unicastProcessor = UnicastProcessor.U8(this.f88735w2);
                            this.f88737y2 = unicastProcessor;
                            long d10 = d();
                            if (d10 == 0) {
                                this.f88737y2 = null;
                                this.f90305v1.clear();
                                this.f88736x2.cancel();
                                pVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                break;
                            }
                            pVar.onNext(unicastProcessor);
                            if (d10 != Long.MAX_VALUE) {
                                b(1);
                            }
                        } else {
                            this.f88736x2.cancel();
                        }
                    } else {
                        unicastProcessor.onNext(NotificationLite.getValue(poll));
                    }
                }
            }
            this.f88737y2 = null;
            nVar.clear();
            Throwable th2 = this.V1;
            if (th2 != null) {
                unicastProcessor.onError(th2);
            } else {
                unicastProcessor.onComplete();
            }
            this.O2.dispose();
        }

        public void onComplete() {
            this.f90307y1 = true;
            if (g()) {
                m();
            }
            this.f90304i1.onComplete();
        }

        public void onError(Throwable th2) {
            this.V1 = th2;
            this.f90307y1 = true;
            if (g()) {
                m();
            }
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.V2) {
                if (c()) {
                    this.f88737y2.onNext(t10);
                    if (f(-1) == 0) {
                        return;
                    }
                } else {
                    this.f90305v1.offer(NotificationLite.next(t10));
                    if (!g()) {
                        return;
                    }
                }
                m();
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88736x2, qVar)) {
                this.f88736x2 = qVar;
                this.f88737y2 = UnicastProcessor.U8(this.f88735w2);
                p<? super V> pVar = this.f90304i1;
                pVar.onSubscribe(this);
                long d10 = d();
                if (d10 != 0) {
                    pVar.onNext(this.f88737y2);
                    if (d10 != Long.MAX_VALUE) {
                        b(1);
                    }
                    if (!this.f90306x1) {
                        SequentialDisposable sequentialDisposable = this.O2;
                        h0 h0Var = this.f88734v2;
                        long j10 = this.f88732b2;
                        if (sequentialDisposable.replace(h0Var.schedulePeriodicallyDirect(this, j10, j10, this.f88733i2))) {
                            qVar.request(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.f90306x1 = true;
                qVar.cancel();
                pVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
            }
        }

        public void request(long j10) {
            l(j10);
        }

        public void run() {
            if (this.f90306x1) {
                this.V2 = true;
            }
            this.f90305v1.offer(f88731w3);
            if (g()) {
                m();
            }
        }
    }

    static final class c<T> extends h<T, Object, j<T>> implements q, Runnable {
        q O2;
        volatile boolean V2;

        /* renamed from: b2  reason: collision with root package name */
        final long f88738b2;

        /* renamed from: i2  reason: collision with root package name */
        final long f88739i2;

        /* renamed from: v2  reason: collision with root package name */
        final TimeUnit f88740v2;

        /* renamed from: w2  reason: collision with root package name */
        final h0.c f88741w2;

        /* renamed from: x2  reason: collision with root package name */
        final int f88742x2;

        /* renamed from: y2  reason: collision with root package name */
        final List<UnicastProcessor<T>> f88743y2 = new LinkedList();

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final UnicastProcessor<T> f88744a;

            a(UnicastProcessor<T> unicastProcessor) {
                this.f88744a = unicastProcessor;
            }

            public void run() {
                c.this.m(this.f88744a);
            }
        }

        static final class b<T> {

            /* renamed from: a  reason: collision with root package name */
            final UnicastProcessor<T> f88746a;

            /* renamed from: b  reason: collision with root package name */
            final boolean f88747b;

            b(UnicastProcessor<T> unicastProcessor, boolean z10) {
                this.f88746a = unicastProcessor;
                this.f88747b = z10;
            }
        }

        c(p<? super j<T>> pVar, long j10, long j11, TimeUnit timeUnit, h0.c cVar, int i10) {
            super(pVar, new MpscLinkedQueue());
            this.f88738b2 = j10;
            this.f88739i2 = j11;
            this.f88740v2 = timeUnit;
            this.f88741w2 = cVar;
            this.f88742x2 = i10;
        }

        public void cancel() {
            this.f90306x1 = true;
        }

        /* access modifiers changed from: package-private */
        public void m(UnicastProcessor<T> unicastProcessor) {
            this.f90305v1.offer(new b(unicastProcessor, false));
            if (g()) {
                n();
            }
        }

        /* access modifiers changed from: package-private */
        public void n() {
            n<U> nVar = this.f90305v1;
            p<? super V> pVar = this.f90304i1;
            List<UnicastProcessor<T>> list = this.f88743y2;
            int i10 = 1;
            while (true) {
                if (this.V2) {
                    this.O2.cancel();
                    nVar.clear();
                    break;
                }
                boolean z10 = this.f90307y1;
                U poll = nVar.poll();
                boolean z11 = poll == null;
                boolean z12 = poll instanceof b;
                if (!z10 || (!z11 && !z12)) {
                    if (z11) {
                        i10 = f(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else if (z12) {
                        b bVar = (b) poll;
                        if (!bVar.f88747b) {
                            list.remove(bVar.f88746a);
                            bVar.f88746a.onComplete();
                            if (list.isEmpty() && this.f90306x1) {
                                this.V2 = true;
                            }
                        } else if (!this.f90306x1) {
                            long d10 = d();
                            if (d10 != 0) {
                                UnicastProcessor U8 = UnicastProcessor.U8(this.f88742x2);
                                list.add(U8);
                                pVar.onNext(U8);
                                if (d10 != Long.MAX_VALUE) {
                                    b(1);
                                }
                                this.f88741w2.schedule(new a(U8), this.f88738b2, this.f88740v2);
                            } else {
                                pVar.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                            }
                        }
                    } else {
                        for (UnicastProcessor<T> onNext : list) {
                            onNext.onNext(poll);
                        }
                    }
                }
            }
            nVar.clear();
            Throwable th2 = this.V1;
            if (th2 != null) {
                for (UnicastProcessor<T> onError : list) {
                    onError.onError(th2);
                }
            } else {
                for (UnicastProcessor<T> onComplete : list) {
                    onComplete.onComplete();
                }
            }
            list.clear();
            this.f88741w2.dispose();
        }

        public void onComplete() {
            this.f90307y1 = true;
            if (g()) {
                n();
            }
            this.f90304i1.onComplete();
        }

        public void onError(Throwable th2) {
            this.V1 = th2;
            this.f90307y1 = true;
            if (g()) {
                n();
            }
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            if (c()) {
                for (UnicastProcessor<T> onNext : this.f88743y2) {
                    onNext.onNext(t10);
                }
                if (f(-1) == 0) {
                    return;
                }
            } else {
                this.f90305v1.offer(t10);
                if (!g()) {
                    return;
                }
            }
            n();
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.O2, qVar)) {
                this.O2 = qVar;
                this.f90304i1.onSubscribe(this);
                if (!this.f90306x1) {
                    long d10 = d();
                    if (d10 != 0) {
                        UnicastProcessor U8 = UnicastProcessor.U8(this.f88742x2);
                        this.f88743y2.add(U8);
                        this.f90304i1.onNext(U8);
                        if (d10 != Long.MAX_VALUE) {
                            b(1);
                        }
                        this.f88741w2.schedule(new a(U8), this.f88738b2, this.f88740v2);
                        h0.c cVar = this.f88741w2;
                        long j10 = this.f88739i2;
                        cVar.schedulePeriodically(this, j10, j10, this.f88740v2);
                        qVar.request(Long.MAX_VALUE);
                        return;
                    }
                    qVar.cancel();
                    this.f90304i1.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                }
            }
        }

        public void request(long j10) {
            l(j10);
        }

        public void run() {
            b bVar = new b(UnicastProcessor.U8(this.f88742x2), true);
            if (!this.f90306x1) {
                this.f90305v1.offer(bVar);
            }
            if (g()) {
                n();
            }
        }
    }

    public k1(j<T> jVar, long j10, long j11, TimeUnit timeUnit, h0 h0Var, long j12, int i10, boolean z10) {
        super(jVar);
        this.f88715c = j10;
        this.f88716d = j11;
        this.f88717e = timeUnit;
        this.f88718f = h0Var;
        this.f88719g = j12;
        this.f88720h = i10;
        this.f88721i = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super j<T>> pVar) {
        e eVar = new e(pVar);
        long j10 = this.f88715c;
        long j11 = this.f88716d;
        if (j10 == j11) {
            long j12 = this.f88719g;
            if (j12 == Long.MAX_VALUE) {
                this.f88548b.k6(new b(eVar, this.f88715c, this.f88717e, this.f88718f, this.f88720h));
            } else {
                this.f88548b.k6(new a(eVar, j10, this.f88717e, this.f88718f, this.f88720h, j12, this.f88721i));
            }
        } else {
            this.f88548b.k6(new c(eVar, j10, j11, this.f88717e, this.f88718f.createWorker(), this.f88720h));
        }
    }
}
