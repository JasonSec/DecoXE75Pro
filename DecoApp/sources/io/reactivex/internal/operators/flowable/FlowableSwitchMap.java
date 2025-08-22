package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableSwitchMap<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f88480c;

    /* renamed from: d  reason: collision with root package name */
    final int f88481d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88482e;

    static final class SwitchMapInnerSubscriber<T, R> extends AtomicReference<q> implements io.reactivex.o<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        final int bufferSize;
        volatile boolean done;
        int fusionMode;
        final long index;
        final SwitchMapSubscriber<T, R> parent;
        volatile pl.o<R> queue;

        SwitchMapInnerSubscriber(SwitchMapSubscriber<T, R> switchMapSubscriber, long j10, int i10) {
            this.parent = switchMapSubscriber;
            this.index = j10;
            this.bufferSize = i10;
        }

        public void a() {
            SubscriptionHelper.cancel(this);
        }

        public void b(long j10) {
            if (this.fusionMode != 1) {
                ((q) get()).request(j10);
            }
        }

        public void onComplete() {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.parent;
            if (this.index == switchMapSubscriber.unique) {
                this.done = true;
                switchMapSubscriber.b();
            }
        }

        public void onError(Throwable th2) {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.parent;
            if (this.index != switchMapSubscriber.unique || !switchMapSubscriber.error.addThrowable(th2)) {
                a.Y(th2);
                return;
            }
            if (!switchMapSubscriber.delayErrors) {
                switchMapSubscriber.upstream.cancel();
                switchMapSubscriber.done = true;
            }
            this.done = true;
            switchMapSubscriber.b();
        }

        public void onNext(R r10) {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.parent;
            if (this.index != switchMapSubscriber.unique) {
                return;
            }
            if (this.fusionMode != 0 || this.queue.offer(r10)) {
                switchMapSubscriber.b();
            } else {
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this, qVar)) {
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.fusionMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.parent.b();
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = lVar;
                        qVar.request((long) this.bufferSize);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.bufferSize);
                qVar.request((long) this.bufferSize);
            }
        }
    }

    static final class SwitchMapSubscriber<T, R> extends AtomicInteger implements io.reactivex.o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        static final SwitchMapInnerSubscriber<Object, Object> f88483a;
        private static final long serialVersionUID = -3491074160481096299L;
        final AtomicReference<SwitchMapInnerSubscriber<T, R>> active = new AtomicReference<>();
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final p<? super R> downstream;
        final AtomicThrowable error;
        final o<? super T, ? extends org.reactivestreams.o<? extends R>> mapper;
        final AtomicLong requested = new AtomicLong();
        volatile long unique;
        q upstream;

        static {
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber = new SwitchMapInnerSubscriber<>((SwitchMapSubscriber) null, -1, 1);
            f88483a = switchMapInnerSubscriber;
            switchMapInnerSubscriber.a();
        }

        SwitchMapSubscriber(p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, boolean z10) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.bufferSize = i10;
            this.delayErrors = z10;
            this.error = new AtomicThrowable();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            SwitchMapInnerSubscriber<Object, Object> andSet;
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber = this.active.get();
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber2 = f88483a;
            if (switchMapInnerSubscriber != switchMapInnerSubscriber2 && (andSet = this.active.getAndSet(switchMapInnerSubscriber2)) != switchMapInnerSubscriber2 && andSet != null) {
                andSet.a();
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x00d4, code lost:
            r14 = true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r17 = this;
                r1 = r17
                int r0 = r17.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                org.reactivestreams.p<? super R> r2 = r1.downstream
                r4 = 1
            L_0x000c:
                boolean r0 = r1.cancelled
                if (r0 == 0) goto L_0x0011
                return
            L_0x0011:
                boolean r0 = r1.done
                if (r0 == 0) goto L_0x005c
                boolean r0 = r1.delayErrors
                if (r0 == 0) goto L_0x0039
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                java.lang.Object r0 = r0.get()
                if (r0 != 0) goto L_0x005c
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L_0x0035
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                java.lang.Throwable r0 = r0.terminate()
                r2.onError(r0)
                goto L_0x0038
            L_0x0035:
                r2.onComplete()
            L_0x0038:
                return
            L_0x0039:
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L_0x0050
            L_0x0043:
                r17.a()
            L_0x0046:
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                java.lang.Throwable r0 = r0.terminate()
                r2.onError(r0)
                return
            L_0x0050:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                java.lang.Object r0 = r0.get()
                if (r0 != 0) goto L_0x005c
                r2.onComplete()
                return
            L_0x005c:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                java.lang.Object r0 = r0.get()
                r5 = r0
                io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber r5 = (io.reactivex.internal.operators.flowable.FlowableSwitchMap.SwitchMapInnerSubscriber) r5
                r6 = 0
                if (r5 == 0) goto L_0x006c
                pl.o<R> r0 = r5.queue
                r7 = r0
                goto L_0x006d
            L_0x006c:
                r7 = r6
            L_0x006d:
                if (r7 == 0) goto L_0x0120
                boolean r0 = r5.done
                if (r0 == 0) goto L_0x009c
                boolean r0 = r1.delayErrors
                if (r0 != 0) goto L_0x008f
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L_0x0082
                goto L_0x0043
            L_0x0082:
                boolean r0 = r7.isEmpty()
                if (r0 == 0) goto L_0x009c
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                androidx.camera.view.o.a(r0, r5, r6)
                goto L_0x000c
            L_0x008f:
                boolean r0 = r7.isEmpty()
                if (r0 == 0) goto L_0x009c
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                androidx.camera.view.o.a(r0, r5, r6)
                goto L_0x000c
            L_0x009c:
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                long r8 = r0.get()
                r10 = 0
                r12 = r10
            L_0x00a5:
                int r0 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
                r14 = 0
                if (r0 == 0) goto L_0x0102
                boolean r0 = r1.cancelled
                if (r0 == 0) goto L_0x00af
                return
            L_0x00af:
                boolean r0 = r5.done
                java.lang.Object r15 = r7.poll()     // Catch:{ all -> 0x00b6 }
                goto L_0x00c5
            L_0x00b6:
                r0 = move-exception
                r15 = r0
                io.reactivex.exceptions.a.b(r15)
                r5.a()
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                r0.addThrowable(r15)
                r15 = r6
                r0 = 1
            L_0x00c5:
                if (r15 != 0) goto L_0x00ca
                r16 = 1
                goto L_0x00cc
            L_0x00ca:
                r16 = r14
            L_0x00cc:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r3 = r1.active
                java.lang.Object r3 = r3.get()
                if (r5 == r3) goto L_0x00d6
            L_0x00d4:
                r14 = 1
                goto L_0x0102
            L_0x00d6:
                if (r0 == 0) goto L_0x00f8
                boolean r0 = r1.delayErrors
                if (r0 != 0) goto L_0x00f0
                io.reactivex.internal.util.AtomicThrowable r0 = r1.error
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L_0x00e8
                goto L_0x0046
            L_0x00e8:
                if (r16 == 0) goto L_0x00f8
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                androidx.camera.view.o.a(r0, r5, r6)
                goto L_0x00d4
            L_0x00f0:
                if (r16 == 0) goto L_0x00f8
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
                androidx.camera.view.o.a(r0, r5, r6)
                goto L_0x00d4
            L_0x00f8:
                if (r16 == 0) goto L_0x00fb
                goto L_0x0102
            L_0x00fb:
                r2.onNext(r15)
                r14 = 1
                long r12 = r12 + r14
                goto L_0x00a5
            L_0x0102:
                int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
                if (r0 == 0) goto L_0x011c
                boolean r0 = r1.cancelled
                if (r0 != 0) goto L_0x011c
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r0 == 0) goto L_0x0119
                java.util.concurrent.atomic.AtomicLong r0 = r1.requested
                long r6 = -r12
                r0.addAndGet(r6)
            L_0x0119:
                r5.b(r12)
            L_0x011c:
                if (r14 == 0) goto L_0x0120
                goto L_0x000c
            L_0x0120:
                int r0 = -r4
                int r4 = r1.addAndGet(r0)
                if (r4 != 0) goto L_0x000c
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableSwitchMap.SwitchMapSubscriber.b():void");
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                a();
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                b();
            }
        }

        public void onError(Throwable th2) {
            if (this.done || !this.error.addThrowable(th2)) {
                a.Y(th2);
                return;
            }
            if (!this.delayErrors) {
                a();
            }
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber;
            if (!this.done) {
                long j10 = this.unique + 1;
                this.unique = j10;
                SwitchMapInnerSubscriber switchMapInnerSubscriber2 = this.active.get();
                if (switchMapInnerSubscriber2 != null) {
                    switchMapInnerSubscriber2.a();
                }
                try {
                    org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The publisher returned is null");
                    SwitchMapInnerSubscriber switchMapInnerSubscriber3 = new SwitchMapInnerSubscriber(this, j10, this.bufferSize);
                    do {
                        switchMapInnerSubscriber = this.active.get();
                        if (switchMapInnerSubscriber == f88483a) {
                            return;
                        }
                    } while (!androidx.camera.view.o.a(this.active, switchMapInnerSubscriber, switchMapInnerSubscriber3));
                    oVar.subscribe(switchMapInnerSubscriber3);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.upstream.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                if (this.unique == 0) {
                    this.upstream.request(Long.MAX_VALUE);
                } else {
                    b();
                }
            }
        }
    }

    public FlowableSwitchMap(j<T> jVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, boolean z10) {
        super(jVar);
        this.f88480c = oVar;
        this.f88481d = i10;
        this.f88482e = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        if (!w0.b(this.f88548b, pVar, this.f88480c)) {
            this.f88548b.k6(new SwitchMapSubscriber(pVar, this.f88480c, this.f88481d, this.f88482e));
        }
    }
}
