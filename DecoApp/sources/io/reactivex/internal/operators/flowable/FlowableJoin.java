package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.a;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends a<TLeft, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? extends TRight> f88335c;

    /* renamed from: d  reason: collision with root package name */
    final ol.o<? super TLeft, ? extends o<TLeftEnd>> f88336d;

    /* renamed from: e  reason: collision with root package name */
    final ol.o<? super TRight, ? extends o<TRightEnd>> f88337e;

    /* renamed from: f  reason: collision with root package name */
    final c<? super TLeft, ? super TRight, ? extends R> f88338f;

    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements q, FlowableGroupJoin.a {

        /* renamed from: a  reason: collision with root package name */
        static final Integer f88339a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final Integer f88340b = 2;

        /* renamed from: c  reason: collision with root package name */
        static final Integer f88341c = 3;

        /* renamed from: d  reason: collision with root package name */
        static final Integer f88342d = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        final AtomicInteger active;
        volatile boolean cancelled;
        final a disposables = new a();
        final p<? super R> downstream;
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final ol.o<? super TLeft, ? extends o<TLeftEnd>> leftEnd;
        int leftIndex;
        final Map<Integer, TLeft> lefts = new LinkedHashMap();
        final io.reactivex.internal.queue.a<Object> queue = new io.reactivex.internal.queue.a<>(j.Y());
        final AtomicLong requested = new AtomicLong();
        final c<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final ol.o<? super TRight, ? extends o<TRightEnd>> rightEnd;
        int rightIndex;
        final Map<Integer, TRight> rights = new LinkedHashMap();

        JoinSubscription(p<? super R> pVar, ol.o<? super TLeft, ? extends o<TLeftEnd>> oVar, ol.o<? super TRight, ? extends o<TRightEnd>> oVar2, c<? super TLeft, ? super TRight, ? extends R> cVar) {
            this.downstream = pVar;
            this.leftEnd = oVar;
            this.rightEnd = oVar2;
            this.resultSelector = cVar;
            this.active = new AtomicInteger(2);
        }

        public void a(Throwable th2) {
            if (ExceptionHelper.a(this.error, th2)) {
                this.active.decrementAndGet();
                g();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void b(boolean z10, Object obj) {
            synchronized (this) {
                this.queue.offer(z10 ? f88339a : f88340b, obj);
            }
            g();
        }

        public void c(Throwable th2) {
            if (ExceptionHelper.a(this.error, th2)) {
                g();
            } else {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                f();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void d(boolean z10, FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.queue.offer(z10 ? f88341c : f88342d, leftRightEndSubscriber);
            }
            g();
        }

        public void e(FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.disposables.c(leftRightSubscriber);
            this.active.decrementAndGet();
            g();
        }

        /* access modifiers changed from: package-private */
        public void f() {
            this.disposables.dispose();
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fc, code lost:
            if (r13 != 0) goto L_0x00fe;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x0198, code lost:
            if (r13 != 0) goto L_0x00fe;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void g() {
            /*
                r17 = this;
                r1 = r17
                int r0 = r17.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                io.reactivex.internal.queue.a<java.lang.Object> r2 = r1.queue
                org.reactivestreams.p<? super R> r3 = r1.downstream
                r0 = 1
                r4 = r0
            L_0x000f:
                boolean r5 = r1.cancelled
                if (r5 == 0) goto L_0x0017
                r2.clear()
                return
            L_0x0017:
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r5 = r1.error
                java.lang.Object r5 = r5.get()
                java.lang.Throwable r5 = (java.lang.Throwable) r5
                if (r5 == 0) goto L_0x002b
                r2.clear()
                r17.f()
                r1.h(r3)
                return
            L_0x002b:
                java.util.concurrent.atomic.AtomicInteger r5 = r1.active
                int r5 = r5.get()
                r6 = 0
                if (r5 != 0) goto L_0x0036
                r5 = r0
                goto L_0x0037
            L_0x0036:
                r5 = r6
            L_0x0037:
                java.lang.Object r7 = r2.poll()
                java.lang.Integer r7 = (java.lang.Integer) r7
                if (r7 != 0) goto L_0x0041
                r8 = r0
                goto L_0x0042
            L_0x0041:
                r8 = r6
            L_0x0042:
                if (r5 == 0) goto L_0x0059
                if (r8 == 0) goto L_0x0059
                java.util.Map<java.lang.Integer, TLeft> r0 = r1.lefts
                r0.clear()
                java.util.Map<java.lang.Integer, TRight> r0 = r1.rights
                r0.clear()
                io.reactivex.disposables.a r0 = r1.disposables
                r0.dispose()
                r3.onComplete()
                return
            L_0x0059:
                if (r8 == 0) goto L_0x0063
                int r4 = -r4
                int r4 = r1.addAndGet(r4)
                if (r4 != 0) goto L_0x000f
                return
            L_0x0063:
                java.lang.Object r5 = r2.poll()
                java.lang.Integer r8 = f88339a
                r9 = 1
                java.lang.String r11 = "Could not emit value due to lack of requests"
                java.lang.String r12 = "The resultSelector returned a null value"
                if (r7 != r8) goto L_0x010a
                int r6 = r1.leftIndex
                int r7 = r6 + 1
                r1.leftIndex = r7
                java.util.Map<java.lang.Integer, TLeft> r7 = r1.lefts
                java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
                r7.put(r8, r5)
                ol.o<? super TLeft, ? extends org.reactivestreams.o<TLeftEnd>> r7 = r1.leftEnd     // Catch:{ all -> 0x0105 }
                java.lang.Object r7 = r7.apply(r5)     // Catch:{ all -> 0x0105 }
                java.lang.String r8 = "The leftEnd returned a null Publisher"
                java.lang.Object r7 = io.reactivex.internal.functions.a.g(r7, r8)     // Catch:{ all -> 0x0105 }
                org.reactivestreams.o r7 = (org.reactivestreams.o) r7     // Catch:{ all -> 0x0105 }
                io.reactivex.internal.operators.flowable.FlowableGroupJoin$LeftRightEndSubscriber r8 = new io.reactivex.internal.operators.flowable.FlowableGroupJoin$LeftRightEndSubscriber
                r8.<init>(r1, r0, r6)
                io.reactivex.disposables.a r6 = r1.disposables
                r6.b(r8)
                r7.subscribe(r8)
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r6 = r1.error
                java.lang.Object r6 = r6.get()
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                if (r6 == 0) goto L_0x00af
                r2.clear()
                r17.f()
                r1.h(r3)
                return
            L_0x00af:
                java.util.concurrent.atomic.AtomicLong r6 = r1.requested
                long r6 = r6.get()
                java.util.Map<java.lang.Integer, TRight> r8 = r1.rights
                java.util.Collection r8 = r8.values()
                java.util.Iterator r8 = r8.iterator()
                r13 = 0
            L_0x00c1:
                boolean r16 = r8.hasNext()
                if (r16 == 0) goto L_0x00f8
                java.lang.Object r0 = r8.next()
                ol.c<? super TLeft, ? super TRight, ? extends R> r15 = r1.resultSelector     // Catch:{ all -> 0x00f3 }
                java.lang.Object r0 = r15.apply(r5, r0)     // Catch:{ all -> 0x00f3 }
                java.lang.Object r0 = io.reactivex.internal.functions.a.g(r0, r12)     // Catch:{ all -> 0x00f3 }
                int r15 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
                if (r15 == 0) goto L_0x00df
                r3.onNext(r0)
                long r13 = r13 + r9
                r0 = 1
                goto L_0x00c1
            L_0x00df:
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                io.reactivex.exceptions.MissingBackpressureException r4 = new io.reactivex.exceptions.MissingBackpressureException
                r4.<init>(r11)
                io.reactivex.internal.util.ExceptionHelper.a(r0, r4)
                r2.clear()
                r17.f()
                r1.h(r3)
                return
            L_0x00f3:
                r0 = move-exception
                r1.i(r0, r3, r2)
                return
            L_0x00f8:
                r5 = 0
                int r0 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r0 == 0) goto L_0x01c1
            L_0x00fe:
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                io.reactivex.internal.util.b.e(r0, r13)
                goto L_0x01c1
            L_0x0105:
                r0 = move-exception
                r1.i(r0, r3, r2)
                return
            L_0x010a:
                java.lang.Integer r0 = f88340b
                if (r7 != r0) goto L_0x01a1
                int r0 = r1.rightIndex
                int r7 = r0 + 1
                r1.rightIndex = r7
                java.util.Map<java.lang.Integer, TRight> r7 = r1.rights
                java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                r7.put(r8, r5)
                ol.o<? super TRight, ? extends org.reactivestreams.o<TRightEnd>> r7 = r1.rightEnd     // Catch:{ all -> 0x019c }
                java.lang.Object r7 = r7.apply(r5)     // Catch:{ all -> 0x019c }
                java.lang.String r8 = "The rightEnd returned a null Publisher"
                java.lang.Object r7 = io.reactivex.internal.functions.a.g(r7, r8)     // Catch:{ all -> 0x019c }
                org.reactivestreams.o r7 = (org.reactivestreams.o) r7     // Catch:{ all -> 0x019c }
                io.reactivex.internal.operators.flowable.FlowableGroupJoin$LeftRightEndSubscriber r8 = new io.reactivex.internal.operators.flowable.FlowableGroupJoin$LeftRightEndSubscriber
                r8.<init>(r1, r6, r0)
                io.reactivex.disposables.a r0 = r1.disposables
                r0.b(r8)
                r7.subscribe(r8)
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L_0x014c
                r2.clear()
                r17.f()
                r1.h(r3)
                return
            L_0x014c:
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                long r6 = r0.get()
                java.util.Map<java.lang.Integer, TLeft> r0 = r1.lefts
                java.util.Collection r0 = r0.values()
                java.util.Iterator r0 = r0.iterator()
                r13 = 0
            L_0x015e:
                boolean r8 = r0.hasNext()
                if (r8 == 0) goto L_0x0194
                java.lang.Object r8 = r0.next()
                ol.c<? super TLeft, ? super TRight, ? extends R> r15 = r1.resultSelector     // Catch:{ all -> 0x018f }
                java.lang.Object r8 = r15.apply(r8, r5)     // Catch:{ all -> 0x018f }
                java.lang.Object r8 = io.reactivex.internal.functions.a.g(r8, r12)     // Catch:{ all -> 0x018f }
                int r15 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
                if (r15 == 0) goto L_0x017b
                r3.onNext(r8)
                long r13 = r13 + r9
                goto L_0x015e
            L_0x017b:
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                io.reactivex.exceptions.MissingBackpressureException r4 = new io.reactivex.exceptions.MissingBackpressureException
                r4.<init>(r11)
                io.reactivex.internal.util.ExceptionHelper.a(r0, r4)
                r2.clear()
                r17.f()
                r1.h(r3)
                return
            L_0x018f:
                r0 = move-exception
                r1.i(r0, r3, r2)
                return
            L_0x0194:
                r5 = 0
                int r0 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r0 == 0) goto L_0x01c1
                goto L_0x00fe
            L_0x019c:
                r0 = move-exception
                r1.i(r0, r3, r2)
                return
            L_0x01a1:
                java.lang.Integer r0 = f88341c
                if (r7 != r0) goto L_0x01b8
                io.reactivex.internal.operators.flowable.FlowableGroupJoin$LeftRightEndSubscriber r5 = (io.reactivex.internal.operators.flowable.FlowableGroupJoin.LeftRightEndSubscriber) r5
                java.util.Map<java.lang.Integer, TLeft> r0 = r1.lefts
            L_0x01a9:
                int r6 = r5.index
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r0.remove(r6)
                io.reactivex.disposables.a r0 = r1.disposables
                r0.a(r5)
                goto L_0x01c1
            L_0x01b8:
                java.lang.Integer r0 = f88342d
                if (r7 != r0) goto L_0x01c1
                io.reactivex.internal.operators.flowable.FlowableGroupJoin$LeftRightEndSubscriber r5 = (io.reactivex.internal.operators.flowable.FlowableGroupJoin.LeftRightEndSubscriber) r5
                java.util.Map<java.lang.Integer, TRight> r0 = r1.rights
                goto L_0x01a9
            L_0x01c1:
                r0 = 1
                goto L_0x000f
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableJoin.JoinSubscription.g():void");
        }

        /* access modifiers changed from: package-private */
        public void h(p<?> pVar) {
            Throwable c10 = ExceptionHelper.c(this.error);
            this.lefts.clear();
            this.rights.clear();
            pVar.onError(c10);
        }

        /* access modifiers changed from: package-private */
        public void i(Throwable th2, p<?> pVar, pl.o<?> oVar) {
            io.reactivex.exceptions.a.b(th2);
            ExceptionHelper.a(this.error, th2);
            oVar.clear();
            f();
            h(pVar);
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
            }
        }
    }

    public FlowableJoin(j<TLeft> jVar, o<? extends TRight> oVar, ol.o<? super TLeft, ? extends o<TLeftEnd>> oVar2, ol.o<? super TRight, ? extends o<TRightEnd>> oVar3, c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(jVar);
        this.f88335c = oVar;
        this.f88336d = oVar2;
        this.f88337e = oVar3;
        this.f88338f = cVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        JoinSubscription joinSubscription = new JoinSubscription(pVar, this.f88336d, this.f88337e, this.f88338f);
        pVar.onSubscribe(joinSubscription);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.disposables.b(leftRightSubscriber);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.disposables.b(leftRightSubscriber2);
        this.f88548b.k6(leftRightSubscriber);
        this.f88335c.subscribe(leftRightSubscriber2);
    }
}
