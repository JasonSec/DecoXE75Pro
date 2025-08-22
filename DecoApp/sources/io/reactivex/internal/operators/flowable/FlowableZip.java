package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableZip<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T>[] f88543b;

    /* renamed from: c  reason: collision with root package name */
    final Iterable<? extends o<? extends T>> f88544c;

    /* renamed from: d  reason: collision with root package name */
    final ol.o<? super Object[], ? extends R> f88545d;

    /* renamed from: e  reason: collision with root package name */
    final int f88546e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f88547f;

    static final class ZipCoordinator<T, R> extends AtomicInteger implements q {
        private static final long serialVersionUID = -2434867452883857743L;
        volatile boolean cancelled;
        final Object[] current;
        final boolean delayErrors;
        final p<? super R> downstream;
        final AtomicThrowable errors;
        final AtomicLong requested;
        final ZipSubscriber<T, R>[] subscribers;
        final ol.o<? super Object[], ? extends R> zipper;

        ZipCoordinator(p<? super R> pVar, ol.o<? super Object[], ? extends R> oVar, int i10, int i11, boolean z10) {
            this.downstream = pVar;
            this.zipper = oVar;
            this.delayErrors = z10;
            ZipSubscriber<T, R>[] zipSubscriberArr = new ZipSubscriber[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                zipSubscriberArr[i12] = new ZipSubscriber<>(this, i11);
            }
            this.current = new Object[i10];
            this.subscribers = zipSubscriberArr;
            this.requested = new AtomicLong();
            this.errors = new AtomicThrowable();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            for (ZipSubscriber<T, R> cancel : this.subscribers) {
                cancel.cancel();
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:114:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:115:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x0092, code lost:
            if (r0 == false) goto L_0x0095;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b0, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b1, code lost:
            io.reactivex.exceptions.a.b(r0);
            a();
            r1.errors.addThrowable(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00be, code lost:
            if (r14 != 0) goto L_0x0125;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c2, code lost:
            if (r1.cancelled == false) goto L_0x00c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c4, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x00c7, code lost:
            if (r1.delayErrors != false) goto L_0x00d3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x00cf, code lost:
            if (r1.errors.get() == null) goto L_0x00d3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d3, code lost:
            r6 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d5, code lost:
            if (r6 >= r4) goto L_0x0125;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x00d7, code lost:
            r0 = r3[r6];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x00db, code lost:
            if (r5[r6] != null) goto L_0x0122;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
            r10 = r0.done;
            r0 = r0.queue;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x00e1, code lost:
            if (r0 == null) goto L_0x00e8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x00e3, code lost:
            r0 = r0.poll();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x00e8, code lost:
            r0 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x00e9, code lost:
            if (r0 != null) goto L_0x00ed;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x00eb, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x00ed, code lost:
            r11 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ef, code lost:
            if (r10 == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x00f1, code lost:
            if (r11 == false) goto L_0x010e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x00f3, code lost:
            a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x00fe, code lost:
            if (((java.lang.Throwable) r1.errors.get()) == null) goto L_0x010a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x0100, code lost:
            r2.onError(r1.errors.terminate());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x010a, code lost:
            r2.onComplete();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x010e, code lost:
            if (r11 != false) goto L_0x0122;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x0110, code lost:
            r5[r6] = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x0113, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x0114, code lost:
            io.reactivex.exceptions.a.b(r0);
            r1.errors.addThrowable(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x011e, code lost:
            if (r1.delayErrors == false) goto L_0x0031;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x0122, code lost:
            r6 = r6 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x0129, code lost:
            if (r12 == 0) goto L_0x0147;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x012b, code lost:
            r0 = r3.length;
            r6 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:0x012e, code lost:
            if (r6 >= r0) goto L_0x0138;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x0130, code lost:
            r3[r6].request(r12);
            r6 = r6 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:0x013f, code lost:
            if (r8 == Long.MAX_VALUE) goto L_0x0147;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:87:0x0141, code lost:
            r1.requested.addAndGet(-r12);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:88:0x0147, code lost:
            r7 = addAndGet(-r7);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r18 = this;
                r1 = r18
                int r0 = r18.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                org.reactivestreams.p<? super R> r2 = r1.downstream
                io.reactivex.internal.operators.flowable.FlowableZip$ZipSubscriber<T, R>[] r3 = r1.subscribers
                int r4 = r3.length
                java.lang.Object[] r5 = r1.current
                r7 = 1
            L_0x0011:
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                long r8 = r0.get()
                r12 = 0
            L_0x0019:
                int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
                r15 = 0
                r16 = 0
                if (r14 == 0) goto L_0x00be
                boolean r0 = r1.cancelled
                if (r0 == 0) goto L_0x0025
                return
            L_0x0025:
                boolean r0 = r1.delayErrors
                if (r0 != 0) goto L_0x003e
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L_0x003e
            L_0x0031:
                r18.a()
            L_0x0034:
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors
                java.lang.Throwable r0 = r0.terminate()
                r2.onError(r0)
                return
            L_0x003e:
                r0 = r16
                r6 = r0
            L_0x0041:
                if (r6 >= r4) goto L_0x0092
                r10 = r3[r6]
                r11 = r5[r6]
                if (r11 != 0) goto L_0x008f
                boolean r11 = r10.done     // Catch:{ all -> 0x0080 }
                pl.o<T> r10 = r10.queue     // Catch:{ all -> 0x0080 }
                if (r10 == 0) goto L_0x0054
                java.lang.Object r10 = r10.poll()     // Catch:{ all -> 0x0080 }
                goto L_0x0055
            L_0x0054:
                r10 = r15
            L_0x0055:
                if (r10 != 0) goto L_0x005a
                r17 = 1
                goto L_0x005c
            L_0x005a:
                r17 = r16
            L_0x005c:
                if (r11 == 0) goto L_0x007b
                if (r17 == 0) goto L_0x007b
                r18.a()     // Catch:{ all -> 0x0080 }
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors     // Catch:{ all -> 0x0080 }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0080 }
                java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x0080 }
                if (r0 == 0) goto L_0x0077
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors     // Catch:{ all -> 0x0080 }
                java.lang.Throwable r0 = r0.terminate()     // Catch:{ all -> 0x0080 }
                r2.onError(r0)     // Catch:{ all -> 0x0080 }
                goto L_0x007a
            L_0x0077:
                r2.onComplete()     // Catch:{ all -> 0x0080 }
            L_0x007a:
                return
            L_0x007b:
                if (r17 != 0) goto L_0x008e
                r5[r6] = r10     // Catch:{ all -> 0x0080 }
                goto L_0x008f
            L_0x0080:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                io.reactivex.internal.util.AtomicThrowable r10 = r1.errors
                r10.addThrowable(r0)
                boolean r0 = r1.delayErrors
                if (r0 != 0) goto L_0x008e
                goto L_0x0031
            L_0x008e:
                r0 = 1
            L_0x008f:
                int r6 = r6 + 1
                goto L_0x0041
            L_0x0092:
                if (r0 == 0) goto L_0x0095
                goto L_0x00be
            L_0x0095:
                ol.o<? super java.lang.Object[], ? extends R> r0 = r1.zipper     // Catch:{ all -> 0x00b0 }
                java.lang.Object r6 = r5.clone()     // Catch:{ all -> 0x00b0 }
                java.lang.Object r0 = r0.apply(r6)     // Catch:{ all -> 0x00b0 }
                java.lang.String r6 = "The zipper returned a null value"
                java.lang.Object r0 = io.reactivex.internal.functions.a.g(r0, r6)     // Catch:{ all -> 0x00b0 }
                r2.onNext(r0)
                r10 = 1
                long r12 = r12 + r10
                java.util.Arrays.fill(r5, r15)
                goto L_0x0019
            L_0x00b0:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                r18.a()
                io.reactivex.internal.util.AtomicThrowable r3 = r1.errors
                r3.addThrowable(r0)
                goto L_0x0034
            L_0x00be:
                if (r14 != 0) goto L_0x0125
                boolean r0 = r1.cancelled
                if (r0 == 0) goto L_0x00c5
                return
            L_0x00c5:
                boolean r0 = r1.delayErrors
                if (r0 != 0) goto L_0x00d3
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L_0x00d3
                goto L_0x0031
            L_0x00d3:
                r6 = r16
            L_0x00d5:
                if (r6 >= r4) goto L_0x0125
                r0 = r3[r6]
                r10 = r5[r6]
                if (r10 != 0) goto L_0x0122
                boolean r10 = r0.done     // Catch:{ all -> 0x0113 }
                pl.o<T> r0 = r0.queue     // Catch:{ all -> 0x0113 }
                if (r0 == 0) goto L_0x00e8
                java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0113 }
                goto L_0x00e9
            L_0x00e8:
                r0 = r15
            L_0x00e9:
                if (r0 != 0) goto L_0x00ed
                r11 = 1
                goto L_0x00ef
            L_0x00ed:
                r11 = r16
            L_0x00ef:
                if (r10 == 0) goto L_0x010e
                if (r11 == 0) goto L_0x010e
                r18.a()     // Catch:{ all -> 0x0113 }
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors     // Catch:{ all -> 0x0113 }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0113 }
                java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x0113 }
                if (r0 == 0) goto L_0x010a
                io.reactivex.internal.util.AtomicThrowable r0 = r1.errors     // Catch:{ all -> 0x0113 }
                java.lang.Throwable r0 = r0.terminate()     // Catch:{ all -> 0x0113 }
                r2.onError(r0)     // Catch:{ all -> 0x0113 }
                goto L_0x010d
            L_0x010a:
                r2.onComplete()     // Catch:{ all -> 0x0113 }
            L_0x010d:
                return
            L_0x010e:
                if (r11 != 0) goto L_0x0122
                r5[r6] = r0     // Catch:{ all -> 0x0113 }
                goto L_0x0122
            L_0x0113:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                io.reactivex.internal.util.AtomicThrowable r10 = r1.errors
                r10.addThrowable(r0)
                boolean r0 = r1.delayErrors
                if (r0 != 0) goto L_0x0122
                goto L_0x0031
            L_0x0122:
                int r6 = r6 + 1
                goto L_0x00d5
            L_0x0125:
                r10 = 0
                int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
                if (r0 == 0) goto L_0x0147
                int r0 = r3.length
                r6 = r16
            L_0x012e:
                if (r6 >= r0) goto L_0x0138
                r10 = r3[r6]
                r10.request(r12)
                int r6 = r6 + 1
                goto L_0x012e
            L_0x0138:
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r0 == 0) goto L_0x0147
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                long r8 = -r12
                r0.addAndGet(r8)
            L_0x0147:
                int r0 = -r7
                int r7 = r1.addAndGet(r0)
                if (r7 != 0) goto L_0x0011
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableZip.ZipCoordinator.b():void");
        }

        /* access modifiers changed from: package-private */
        public void c(ZipSubscriber<T, R> zipSubscriber, Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                zipSubscriber.done = true;
                b();
                return;
            }
            a.Y(th2);
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                a();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(o<? extends T>[] oVarArr, int i10) {
            ZipSubscriber<T, R>[] zipSubscriberArr = this.subscribers;
            int i11 = 0;
            while (i11 < i10 && !this.cancelled) {
                if (this.delayErrors || this.errors.get() == null) {
                    oVarArr[i11].subscribe(zipSubscriberArr[i11]);
                    i11++;
                } else {
                    return;
                }
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                b();
            }
        }
    }

    static final class ZipSubscriber<T, R> extends AtomicReference<q> implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = -4627193790118206028L;
        volatile boolean done;
        final int limit;
        final ZipCoordinator<T, R> parent;
        final int prefetch;
        long produced;
        pl.o<T> queue;
        int sourceMode;

        ZipSubscriber(ZipCoordinator<T, R> zipCoordinator, int i10) {
            this.parent = zipCoordinator;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            this.done = true;
            this.parent.b();
        }

        public void onError(Throwable th2) {
            this.parent.c(this, th2);
        }

        public void onNext(T t10) {
            if (this.sourceMode != 2) {
                this.queue.offer(t10);
            }
            this.parent.b();
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this, qVar)) {
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.parent.b();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        qVar.request((long) this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                qVar.request((long) this.prefetch);
            }
        }

        public void request(long j10) {
            if (this.sourceMode != 1) {
                long j11 = this.produced + j10;
                if (j11 >= ((long) this.limit)) {
                    this.produced = 0;
                    ((q) get()).request(j11);
                    return;
                }
                this.produced = j11;
            }
        }
    }

    public FlowableZip(o<? extends T>[] oVarArr, Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f88543b = oVarArr;
        this.f88544c = iterable;
        this.f88545d = oVar;
        this.f88546e = i10;
        this.f88547f = z10;
    }

    public void l6(p<? super R> pVar) {
        int i10;
        o<? extends T>[] oVarArr = this.f88543b;
        if (oVarArr == null) {
            oVarArr = new o[8];
            i10 = 0;
            for (o<? extends T> oVar : this.f88544c) {
                if (i10 == oVarArr.length) {
                    o<? extends T>[] oVarArr2 = new o[((i10 >> 2) + i10)];
                    System.arraycopy(oVarArr, 0, oVarArr2, 0, i10);
                    oVarArr = oVarArr2;
                }
                oVarArr[i10] = oVar;
                i10++;
            }
        } else {
            i10 = oVarArr.length;
        }
        int i11 = i10;
        if (i11 == 0) {
            EmptySubscription.complete(pVar);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(pVar, this.f88545d, i11, this.f88546e, this.f88547f);
        pVar.onSubscribe(zipCoordinator);
        zipCoordinator.d(oVarArr, i11);
    }
}
