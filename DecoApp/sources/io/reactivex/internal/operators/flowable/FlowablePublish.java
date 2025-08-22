package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.h;
import pl.l;

public final class FlowablePublish<T> extends io.reactivex.flowables.a<T> implements h<T>, s0<T> {

    /* renamed from: f  reason: collision with root package name */
    static final long f88369f = Long.MIN_VALUE;

    /* renamed from: b  reason: collision with root package name */
    final j<T> f88370b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<PublishSubscriber<T>> f88371c;

    /* renamed from: d  reason: collision with root package name */
    final int f88372d;

    /* renamed from: e  reason: collision with root package name */
    final o<T> f88373e;

    static final class InnerSubscriber<T> extends AtomicLong implements q {
        private static final long serialVersionUID = -4453897557930727610L;
        final p<? super T> child;
        long emitted;
        volatile PublishSubscriber<T> parent;

        InnerSubscriber(p<? super T> pVar) {
            this.child = pVar;
        }

        public void cancel() {
            PublishSubscriber<T> publishSubscriber;
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (publishSubscriber = this.parent) != null) {
                publishSubscriber.d(this);
                publishSubscriber.c();
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.b(this, j10);
                PublishSubscriber<T> publishSubscriber = this.parent;
                if (publishSubscriber != null) {
                    publishSubscriber.c();
                }
            }
        }
    }

    static final class PublishSubscriber<T> extends AtomicInteger implements io.reactivex.o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        static final InnerSubscriber[] f88374a = new InnerSubscriber[0];

        /* renamed from: b  reason: collision with root package name */
        static final InnerSubscriber[] f88375b = new InnerSubscriber[0];
        private static final long serialVersionUID = -202316842419149694L;
        final int bufferSize;
        final AtomicReference<PublishSubscriber<T>> current;
        volatile pl.o<T> queue;
        final AtomicBoolean shouldConnect;
        int sourceMode;
        final AtomicReference<InnerSubscriber<T>[]> subscribers = new AtomicReference<>(f88374a);
        volatile Object terminalEvent;
        final AtomicReference<q> upstream = new AtomicReference<>();

        PublishSubscriber(AtomicReference<PublishSubscriber<T>> atomicReference, int i10) {
            this.current = atomicReference;
            this.shouldConnect = new AtomicBoolean();
            this.bufferSize = i10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                if (innerSubscriberArr == f88375b) {
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[(length + 1)];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!androidx.camera.view.o.a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean b(Object obj, boolean z10) {
            int i10 = 0;
            if (obj != null) {
                if (!NotificationLite.isComplete(obj)) {
                    Throwable error = NotificationLite.getError(obj);
                    androidx.camera.view.o.a(this.current, this, (Object) null);
                    InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) this.subscribers.getAndSet(f88375b);
                    if (innerSubscriberArr.length != 0) {
                        int length = innerSubscriberArr.length;
                        while (i10 < length) {
                            innerSubscriberArr[i10].child.onError(error);
                            i10++;
                        }
                    } else {
                        io.reactivex.plugins.a.Y(error);
                    }
                    return true;
                } else if (z10) {
                    androidx.camera.view.o.a(this.current, this, (Object) null);
                    InnerSubscriber[] innerSubscriberArr2 = (InnerSubscriber[]) this.subscribers.getAndSet(f88375b);
                    int length2 = innerSubscriberArr2.length;
                    while (i10 < length2) {
                        innerSubscriberArr2[i10].child.onComplete();
                        i10++;
                    }
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x013b, code lost:
            if (r11 == 0) goto L_0x014e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x013d, code lost:
            r3 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x0140, code lost:
            if (r1.sourceMode == 1) goto L_0x014f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x0142, code lost:
            r1.upstream.get().request(r12);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x014e, code lost:
            r3 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x0153, code lost:
            if (r14 == 0) goto L_0x0159;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x0155, code lost:
            if (r8 != false) goto L_0x0159;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:94:0x0014, code lost:
            continue;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c() {
            /*
                r25 = this;
                r1 = r25
                int r0 = r25.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber<T>[]> r2 = r1.subscribers
                java.lang.Object r0 = r2.get()
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber[] r0 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r0
                r3 = 1
                r4 = r0
                r5 = r3
            L_0x0014:
                java.lang.Object r0 = r1.terminalEvent
                pl.o<T> r6 = r1.queue
                if (r6 == 0) goto L_0x0023
                boolean r8 = r6.isEmpty()
                if (r8 == 0) goto L_0x0021
                goto L_0x0023
            L_0x0021:
                r8 = 0
                goto L_0x0024
            L_0x0023:
                r8 = r3
            L_0x0024:
                boolean r0 = r1.b(r0, r8)
                if (r0 == 0) goto L_0x002b
                return
            L_0x002b:
                if (r8 != 0) goto L_0x0159
                int r0 = r4.length
                int r9 = r4.length
                r12 = 0
                r13 = 0
                r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L_0x0036:
                r16 = -9223372036854775808
                if (r12 >= r9) goto L_0x0052
                r7 = r4[r12]
                long r18 = r7.get()
                int r16 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
                if (r16 == 0) goto L_0x004d
                long r10 = r7.emitted
                long r10 = r18 - r10
                long r14 = java.lang.Math.min(r14, r10)
                goto L_0x004f
            L_0x004d:
                int r13 = r13 + 1
            L_0x004f:
                int r12 = r12 + 1
                goto L_0x0036
            L_0x0052:
                r9 = 1
                if (r0 != r13) goto L_0x0090
                java.lang.Object r0 = r1.terminalEvent
                java.lang.Object r7 = r6.poll()     // Catch:{ all -> 0x005d }
                goto L_0x0074
            L_0x005d:
                r0 = move-exception
                r6 = r0
                io.reactivex.exceptions.a.b(r6)
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r0 = r1.upstream
                java.lang.Object r0 = r0.get()
                org.reactivestreams.q r0 = (org.reactivestreams.q) r0
                r0.cancel()
                java.lang.Object r0 = io.reactivex.internal.util.NotificationLite.error(r6)
                r1.terminalEvent = r0
                r7 = 0
            L_0x0074:
                if (r7 != 0) goto L_0x0078
                r7 = r3
                goto L_0x0079
            L_0x0078:
                r7 = 0
            L_0x0079:
                boolean r0 = r1.b(r0, r7)
                if (r0 == 0) goto L_0x0080
                return
            L_0x0080:
                int r0 = r1.sourceMode
                if (r0 == r3) goto L_0x0014
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r0 = r1.upstream
                java.lang.Object r0 = r0.get()
                org.reactivestreams.q r0 = (org.reactivestreams.q) r0
                r0.request(r9)
                goto L_0x0014
            L_0x0090:
                r11 = 0
            L_0x0091:
                long r12 = (long) r11
                int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r0 >= 0) goto L_0x013b
                java.lang.Object r0 = r1.terminalEvent
                java.lang.Object r8 = r6.poll()     // Catch:{ all -> 0x009d }
                goto L_0x00b4
            L_0x009d:
                r0 = move-exception
                r8 = r0
                io.reactivex.exceptions.a.b(r8)
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r0 = r1.upstream
                java.lang.Object r0 = r0.get()
                org.reactivestreams.q r0 = (org.reactivestreams.q) r0
                r0.cancel()
                java.lang.Object r0 = io.reactivex.internal.util.NotificationLite.error(r8)
                r1.terminalEvent = r0
                r8 = 0
            L_0x00b4:
                if (r8 != 0) goto L_0x00b8
                r7 = r3
                goto L_0x00b9
            L_0x00b8:
                r7 = 0
            L_0x00b9:
                boolean r0 = r1.b(r0, r7)
                if (r0 == 0) goto L_0x00c0
                return
            L_0x00c0:
                if (r7 == 0) goto L_0x00c5
                r8 = r7
                goto L_0x013b
            L_0x00c5:
                java.lang.Object r0 = io.reactivex.internal.util.NotificationLite.getValue(r8)
                int r8 = r4.length
                r12 = 0
                r13 = 0
            L_0x00cc:
                if (r12 >= r8) goto L_0x0107
                r3 = r4[r12]
                long r22 = r3.get()
                int r24 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
                if (r24 == 0) goto L_0x00f5
                r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r22 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
                if (r22 == 0) goto L_0x00eb
                r22 = r6
                r23 = r7
                long r6 = r3.emitted
                long r6 = r6 + r9
                r3.emitted = r6
                goto L_0x00ef
            L_0x00eb:
                r22 = r6
                r23 = r7
            L_0x00ef:
                org.reactivestreams.p<? super T> r3 = r3.child
                r3.onNext(r0)
                goto L_0x00ff
            L_0x00f5:
                r22 = r6
                r23 = r7
                r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r13 = 1
            L_0x00ff:
                int r12 = r12 + 1
                r6 = r22
                r7 = r23
                r3 = 1
                goto L_0x00cc
            L_0x0107:
                r22 = r6
                r23 = r7
                r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r11 = r11 + 1
                java.lang.Object r0 = r2.get()
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber[] r0 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r0
                if (r13 != 0) goto L_0x0124
                if (r0 == r4) goto L_0x011d
                goto L_0x0124
            L_0x011d:
                r6 = r22
                r8 = r23
                r3 = 1
                goto L_0x0091
            L_0x0124:
                if (r11 == 0) goto L_0x0137
                int r3 = r1.sourceMode
                r4 = 1
                if (r3 == r4) goto L_0x0137
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r3 = r1.upstream
                java.lang.Object r3 = r3.get()
                org.reactivestreams.q r3 = (org.reactivestreams.q) r3
                long r6 = (long) r11
                r3.request(r6)
            L_0x0137:
                r4 = r0
                r3 = 1
                goto L_0x0014
            L_0x013b:
                if (r11 == 0) goto L_0x014e
                int r0 = r1.sourceMode
                r3 = 1
                if (r0 == r3) goto L_0x014f
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r0 = r1.upstream
                java.lang.Object r0 = r0.get()
                org.reactivestreams.q r0 = (org.reactivestreams.q) r0
                r0.request(r12)
                goto L_0x014f
            L_0x014e:
                r3 = 1
            L_0x014f:
                r6 = 0
                int r0 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
                if (r0 == 0) goto L_0x0159
                if (r8 != 0) goto L_0x0159
                goto L_0x0014
            L_0x0159:
                int r0 = -r5
                int r5 = r1.addAndGet(r0)
                if (r5 != 0) goto L_0x0161
                return
            L_0x0161:
                java.lang.Object r0 = r2.get()
                r4 = r0
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber[] r4 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r4
                goto L_0x0014
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber.c():void");
        }

        /* access modifiers changed from: package-private */
        public void d(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (innerSubscriberArr[i10].equals(innerSubscriber)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerSubscriberArr2 = f88374a;
                        } else {
                            InnerSubscriber[] innerSubscriberArr3 = new InnerSubscriber[(length - 1)];
                            System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i10);
                            System.arraycopy(innerSubscriberArr, i10 + 1, innerSubscriberArr3, i10, (length - i10) - 1);
                            innerSubscriberArr2 = innerSubscriberArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!androidx.camera.view.o.a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
        }

        public void dispose() {
            InnerSubscriber<T>[] innerSubscriberArr = this.subscribers.get();
            InnerSubscriber<T>[] innerSubscriberArr2 = f88375b;
            if (innerSubscriberArr != innerSubscriberArr2 && ((InnerSubscriber[]) this.subscribers.getAndSet(innerSubscriberArr2)) != innerSubscriberArr2) {
                androidx.camera.view.o.a(this.current, this, (Object) null);
                SubscriptionHelper.cancel(this.upstream);
            }
        }

        public boolean isDisposed() {
            return this.subscribers.get() == f88375b;
        }

        public void onComplete() {
            if (this.terminalEvent == null) {
                this.terminalEvent = NotificationLite.complete();
                c();
            }
        }

        public void onError(Throwable th2) {
            if (this.terminalEvent == null) {
                this.terminalEvent = NotificationLite.error(th2);
                c();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            if (this.sourceMode != 0 || this.queue.offer(t10)) {
                c();
            } else {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this.upstream, qVar)) {
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.terminalEvent = NotificationLite.complete();
                        c();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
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

    static final class a<T> implements o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicReference<PublishSubscriber<T>> f88376a;

        /* renamed from: b  reason: collision with root package name */
        private final int f88377b;

        a(AtomicReference<PublishSubscriber<T>> atomicReference, int i10) {
            this.f88376a = atomicReference;
            this.f88377b = i10;
        }

        public void subscribe(p<? super T> pVar) {
            PublishSubscriber<T> publishSubscriber;
            InnerSubscriber innerSubscriber = new InnerSubscriber(pVar);
            pVar.onSubscribe(innerSubscriber);
            while (true) {
                publishSubscriber = this.f88376a.get();
                if (publishSubscriber == null || publishSubscriber.isDisposed()) {
                    PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.f88376a, this.f88377b);
                    if (!androidx.camera.view.o.a(this.f88376a, publishSubscriber, publishSubscriber2)) {
                        continue;
                    } else {
                        publishSubscriber = publishSubscriber2;
                    }
                }
                if (publishSubscriber.a(innerSubscriber)) {
                    break;
                }
            }
            if (innerSubscriber.get() == Long.MIN_VALUE) {
                publishSubscriber.d(innerSubscriber);
            } else {
                innerSubscriber.parent = publishSubscriber;
            }
            publishSubscriber.c();
        }
    }

    private FlowablePublish(o<T> oVar, j<T> jVar, AtomicReference<PublishSubscriber<T>> atomicReference, int i10) {
        this.f88373e = oVar;
        this.f88370b = jVar;
        this.f88371c = atomicReference;
        this.f88372d = i10;
    }

    public static <T> io.reactivex.flowables.a<T> Z8(j<T> jVar, int i10) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.T(new FlowablePublish(new a(atomicReference, i10), jVar, atomicReference, i10));
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void R8(ol.g<? super io.reactivex.disposables.b> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber<T>> r0 = r4.f88371c
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber r0 = (io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber) r0
            if (r0 == 0) goto L_0x0010
            boolean r1 = r0.isDisposed()
            if (r1 == 0) goto L_0x0023
        L_0x0010:
            io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber<T>> r2 = r4.f88371c
            int r3 = r4.f88372d
            r1.<init>(r2, r3)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber<T>> r2 = r4.f88371c
            boolean r0 = androidx.camera.view.o.a(r2, r0, r1)
            if (r0 != 0) goto L_0x0022
            goto L_0x0000
        L_0x0022:
            r0 = r1
        L_0x0023:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.shouldConnect
            boolean r1 = r1.get()
            r2 = 0
            if (r1 != 0) goto L_0x0036
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.shouldConnect
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)
            if (r1 == 0) goto L_0x0036
            r2 = r3
        L_0x0036:
            r5.accept(r0)     // Catch:{ all -> 0x0041 }
            if (r2 == 0) goto L_0x0040
            io.reactivex.j<T> r5 = r4.f88370b
            r5.k6(r0)
        L_0x0040:
            return
        L_0x0041:
            r5 = move-exception
            io.reactivex.exceptions.a.b(r5)
            java.lang.RuntimeException r5 = io.reactivex.internal.util.ExceptionHelper.f(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublish.R8(ol.g):void");
    }

    public o<T> a() {
        return this.f88370b;
    }

    public int b() {
        return this.f88372d;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88373e.subscribe(pVar);
    }

    public o<T> source() {
        return this.f88370b;
    }
}
