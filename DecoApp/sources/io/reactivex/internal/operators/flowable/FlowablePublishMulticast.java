package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.n;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowablePublishMulticast<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super j<T>, ? extends org.reactivestreams.o<? extends R>> f88383c;

    /* renamed from: d  reason: collision with root package name */
    final int f88384d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88385e;

    static final class MulticastSubscription<T> extends AtomicLong implements q {
        private static final long serialVersionUID = 8664815189257569791L;
        final p<? super T> downstream;
        long emitted;
        final a<T> parent;

        MulticastSubscription(p<? super T> pVar, a<T> aVar) {
            this.downstream = pVar;
            this.parent = aVar;
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }

        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.R8(this);
                this.parent.P8();
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.b(this, j10);
                this.parent.P8();
            }
        }
    }

    static final class a<T> extends j<T> implements io.reactivex.o<T>, io.reactivex.disposables.b {

        /* renamed from: m  reason: collision with root package name */
        static final MulticastSubscription[] f88386m = new MulticastSubscription[0];

        /* renamed from: n  reason: collision with root package name */
        static final MulticastSubscription[] f88387n = new MulticastSubscription[0];

        /* renamed from: b  reason: collision with root package name */
        final AtomicInteger f88388b = new AtomicInteger();

        /* renamed from: c  reason: collision with root package name */
        final AtomicReference<MulticastSubscription<T>[]> f88389c = new AtomicReference<>(f88386m);

        /* renamed from: d  reason: collision with root package name */
        final int f88390d;

        /* renamed from: e  reason: collision with root package name */
        final int f88391e;

        /* renamed from: f  reason: collision with root package name */
        final boolean f88392f;

        /* renamed from: g  reason: collision with root package name */
        final AtomicReference<q> f88393g = new AtomicReference<>();

        /* renamed from: h  reason: collision with root package name */
        volatile pl.o<T> f88394h;

        /* renamed from: i  reason: collision with root package name */
        int f88395i;

        /* renamed from: j  reason: collision with root package name */
        volatile boolean f88396j;

        /* renamed from: k  reason: collision with root package name */
        Throwable f88397k;

        /* renamed from: l  reason: collision with root package name */
        int f88398l;

        a(int i10, boolean z10) {
            this.f88390d = i10;
            this.f88391e = i10 - (i10 >> 2);
            this.f88392f = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean N8(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = (MulticastSubscription[]) this.f88389c.get();
                if (multicastSubscriptionArr == f88387n) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[(length + 1)];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!androidx.camera.view.o.a(this.f88389c, multicastSubscriptionArr, multicastSubscriptionArr2));
            return true;
        }

        /* access modifiers changed from: package-private */
        public void O8() {
            for (MulticastSubscription multicastSubscription : (MulticastSubscription[]) this.f88389c.getAndSet(f88387n)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.downstream.onComplete();
                }
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:125:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:126:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x00f8, code lost:
            if (r7 != 0) goto L_0x012a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x00fe, code lost:
            if (isDisposed() == false) goto L_0x0104;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x0100, code lost:
            r0.clear();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x0103, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x0104, code lost:
            r5 = r1.f88396j;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x0106, code lost:
            if (r5 == false) goto L_0x0114;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x010a, code lost:
            if (r1.f88392f != false) goto L_0x0114;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:0x010c, code lost:
            r6 = r1.f88397k;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x010e, code lost:
            if (r6 == null) goto L_0x0114;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:85:0x0110, code lost:
            Q8(r6);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:0x0113, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:87:0x0114, code lost:
            if (r5 == false) goto L_0x012a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:89:0x011a, code lost:
            if (r0.isEmpty() == false) goto L_0x012a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:90:0x011c, code lost:
            r0 = r1.f88397k;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:91:0x011e, code lost:
            if (r0 == null) goto L_0x0124;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x0120, code lost:
            Q8(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x0124, code lost:
            O8();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void P8() {
            /*
                r24 = this;
                r1 = r24
                java.util.concurrent.atomic.AtomicInteger r0 = r1.f88388b
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L_0x000b
                return
            L_0x000b:
                pl.o<T> r0 = r1.f88394h
                int r2 = r1.f88398l
                int r3 = r1.f88391e
                int r4 = r1.f88395i
                r6 = 1
                if (r4 == r6) goto L_0x0018
                r4 = r6
                goto L_0x0019
            L_0x0018:
                r4 = 0
            L_0x0019:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishMulticast$MulticastSubscription<T>[]> r7 = r1.f88389c
                java.lang.Object r8 = r7.get()
                io.reactivex.internal.operators.flowable.FlowablePublishMulticast$MulticastSubscription[] r8 = (io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastSubscription[]) r8
                r9 = r6
            L_0x0022:
                int r10 = r8.length
                if (r0 == 0) goto L_0x0128
                if (r10 == 0) goto L_0x0128
                int r11 = r8.length
                r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r15 = r12
                r14 = 0
            L_0x002f:
                r17 = -9223372036854775808
                if (r14 >= r11) goto L_0x0052
                r5 = r8[r14]
                long r19 = r5.get()
                r21 = r7
                long r6 = r5.emitted
                long r19 = r19 - r6
                int r5 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
                if (r5 == 0) goto L_0x004a
                int r5 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
                if (r5 <= 0) goto L_0x004c
                r15 = r19
                goto L_0x004c
            L_0x004a:
                int r10 = r10 + -1
            L_0x004c:
                int r14 = r14 + 1
                r7 = r21
                r6 = 1
                goto L_0x002f
            L_0x0052:
                r21 = r7
                r5 = 0
                if (r10 != 0) goto L_0x0059
                r15 = r5
            L_0x0059:
                int r7 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
                if (r7 == 0) goto L_0x00f8
                boolean r10 = r24.isDisposed()
                if (r10 == 0) goto L_0x0067
                r0.clear()
                return
            L_0x0067:
                boolean r10 = r1.f88396j
                if (r10 == 0) goto L_0x0077
                boolean r11 = r1.f88392f
                if (r11 != 0) goto L_0x0077
                java.lang.Throwable r11 = r1.f88397k
                if (r11 == 0) goto L_0x0077
                r1.Q8(r11)
                return
            L_0x0077:
                java.lang.Object r11 = r0.poll()     // Catch:{ all -> 0x00ea }
                if (r11 != 0) goto L_0x007f
                r14 = 1
                goto L_0x0080
            L_0x007f:
                r14 = 0
            L_0x0080:
                if (r10 == 0) goto L_0x0090
                if (r14 == 0) goto L_0x0090
                java.lang.Throwable r0 = r1.f88397k
                if (r0 == 0) goto L_0x008c
                r1.Q8(r0)
                goto L_0x008f
            L_0x008c:
                r24.O8()
            L_0x008f:
                return
            L_0x0090:
                if (r14 == 0) goto L_0x0093
                goto L_0x00f8
            L_0x0093:
                int r7 = r8.length
                r10 = 0
                r14 = 0
            L_0x0096:
                r19 = 1
                if (r10 >= r7) goto L_0x00bf
                r5 = r8[r10]
                long r22 = r5.get()
                int r6 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
                if (r6 == 0) goto L_0x00b4
                int r6 = (r22 > r12 ? 1 : (r22 == r12 ? 0 : -1))
                if (r6 == 0) goto L_0x00ae
                long r12 = r5.emitted
                long r12 = r12 + r19
                r5.emitted = r12
            L_0x00ae:
                org.reactivestreams.p<? super T> r5 = r5.downstream
                r5.onNext(r11)
                goto L_0x00b5
            L_0x00b4:
                r14 = 1
            L_0x00b5:
                int r10 = r10 + 1
                r5 = 0
                r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                goto L_0x0096
            L_0x00bf:
                long r15 = r15 - r19
                if (r4 == 0) goto L_0x00d4
                int r2 = r2 + 1
                if (r2 != r3) goto L_0x00d4
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r2 = r1.f88393g
                java.lang.Object r2 = r2.get()
                org.reactivestreams.q r2 = (org.reactivestreams.q) r2
                long r5 = (long) r3
                r2.request(r5)
                r2 = 0
            L_0x00d4:
                java.lang.Object r5 = r21.get()
                io.reactivex.internal.operators.flowable.FlowablePublishMulticast$MulticastSubscription[] r5 = (io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastSubscription[]) r5
                if (r14 != 0) goto L_0x00e8
                if (r5 == r8) goto L_0x00df
                goto L_0x00e8
            L_0x00df:
                r5 = 0
                r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                goto L_0x0059
            L_0x00e8:
                r8 = r5
                goto L_0x0141
            L_0x00ea:
                r0 = move-exception
                r2 = r0
                io.reactivex.exceptions.a.b(r2)
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r0 = r1.f88393g
                io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r0)
                r1.Q8(r2)
                return
            L_0x00f8:
                if (r7 != 0) goto L_0x012a
                boolean r5 = r24.isDisposed()
                if (r5 == 0) goto L_0x0104
                r0.clear()
                return
            L_0x0104:
                boolean r5 = r1.f88396j
                if (r5 == 0) goto L_0x0114
                boolean r6 = r1.f88392f
                if (r6 != 0) goto L_0x0114
                java.lang.Throwable r6 = r1.f88397k
                if (r6 == 0) goto L_0x0114
                r1.Q8(r6)
                return
            L_0x0114:
                if (r5 == 0) goto L_0x012a
                boolean r5 = r0.isEmpty()
                if (r5 == 0) goto L_0x012a
                java.lang.Throwable r0 = r1.f88397k
                if (r0 == 0) goto L_0x0124
                r1.Q8(r0)
                goto L_0x0127
            L_0x0124:
                r24.O8()
            L_0x0127:
                return
            L_0x0128:
                r21 = r7
            L_0x012a:
                r1.f88398l = r2
                java.util.concurrent.atomic.AtomicInteger r5 = r1.f88388b
                int r6 = -r9
                int r9 = r5.addAndGet(r6)
                if (r9 != 0) goto L_0x0136
                return
            L_0x0136:
                if (r0 != 0) goto L_0x013a
                pl.o<T> r0 = r1.f88394h
            L_0x013a:
                java.lang.Object r5 = r21.get()
                r8 = r5
                io.reactivex.internal.operators.flowable.FlowablePublishMulticast$MulticastSubscription[] r8 = (io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastSubscription[]) r8
            L_0x0141:
                r7 = r21
                r6 = 1
                goto L_0x0022
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublishMulticast.a.P8():void");
        }

        /* access modifiers changed from: package-private */
        public void Q8(Throwable th2) {
            for (MulticastSubscription multicastSubscription : (MulticastSubscription[]) this.f88389c.getAndSet(f88387n)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.downstream.onError(th2);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void R8(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = (MulticastSubscription[]) this.f88389c.get();
                int length = multicastSubscriptionArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (multicastSubscriptionArr[i10] == multicastSubscription) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            multicastSubscriptionArr2 = f88386m;
                        } else {
                            MulticastSubscription[] multicastSubscriptionArr3 = new MulticastSubscription[(length - 1)];
                            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr3, 0, i10);
                            System.arraycopy(multicastSubscriptionArr, i10 + 1, multicastSubscriptionArr3, i10, (length - i10) - 1);
                            multicastSubscriptionArr2 = multicastSubscriptionArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!androidx.camera.view.o.a(this.f88389c, multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        public void dispose() {
            pl.o<T> oVar;
            SubscriptionHelper.cancel(this.f88393g);
            if (this.f88388b.getAndIncrement() == 0 && (oVar = this.f88394h) != null) {
                oVar.clear();
            }
        }

        public boolean isDisposed() {
            return this.f88393g.get() == SubscriptionHelper.CANCELLED;
        }

        /* access modifiers changed from: protected */
        public void l6(p<? super T> pVar) {
            MulticastSubscription multicastSubscription = new MulticastSubscription(pVar, this);
            pVar.onSubscribe(multicastSubscription);
            if (!N8(multicastSubscription)) {
                Throwable th2 = this.f88397k;
                if (th2 != null) {
                    pVar.onError(th2);
                } else {
                    pVar.onComplete();
                }
            } else if (multicastSubscription.a()) {
                R8(multicastSubscription);
            } else {
                P8();
            }
        }

        public void onComplete() {
            if (!this.f88396j) {
                this.f88396j = true;
                P8();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88396j) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88397k = th2;
            this.f88396j = true;
            P8();
        }

        public void onNext(T t10) {
            if (!this.f88396j) {
                if (this.f88395i != 0 || this.f88394h.offer(t10)) {
                    P8();
                    return;
                }
                this.f88393g.get().cancel();
                onError(new MissingBackpressureException());
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this.f88393g, qVar)) {
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f88395i = requestFusion;
                        this.f88394h = lVar;
                        this.f88396j = true;
                        P8();
                        return;
                    } else if (requestFusion == 2) {
                        this.f88395i = requestFusion;
                        this.f88394h = lVar;
                        n.j(qVar, this.f88390d);
                        return;
                    }
                }
                this.f88394h = n.c(this.f88390d);
                n.j(qVar, this.f88390d);
            }
        }
    }

    static final class b<R> implements io.reactivex.o<R>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super R> f88399a;

        /* renamed from: b  reason: collision with root package name */
        final a<?> f88400b;

        /* renamed from: c  reason: collision with root package name */
        q f88401c;

        b(p<? super R> pVar, a<?> aVar) {
            this.f88399a = pVar;
            this.f88400b = aVar;
        }

        public void cancel() {
            this.f88401c.cancel();
            this.f88400b.dispose();
        }

        public void onComplete() {
            this.f88399a.onComplete();
            this.f88400b.dispose();
        }

        public void onError(Throwable th2) {
            this.f88399a.onError(th2);
            this.f88400b.dispose();
        }

        public void onNext(R r10) {
            this.f88399a.onNext(r10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88401c, qVar)) {
                this.f88401c = qVar;
                this.f88399a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88401c.request(j10);
        }
    }

    public FlowablePublishMulticast(j<T> jVar, o<? super j<T>, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, boolean z10) {
        super(jVar);
        this.f88383c = oVar;
        this.f88384d = i10;
        this.f88385e = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        a aVar = new a(this.f88384d, this.f88385e);
        try {
            ((org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88383c.apply(aVar), "selector returned a null Publisher")).subscribe(new b(pVar, aVar));
            this.f88548b.k6(aVar);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
