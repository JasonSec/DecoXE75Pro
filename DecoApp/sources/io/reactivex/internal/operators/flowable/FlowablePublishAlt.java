package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.a;
import io.reactivex.internal.disposables.c;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.h;
import pl.l;

public final class FlowablePublishAlt<T> extends a<T> implements h<T>, c {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88378b;

    /* renamed from: c  reason: collision with root package name */
    final int f88379c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicReference<PublishConnection<T>> f88380d = new AtomicReference<>();

    static final class InnerSubscription<T> extends AtomicLong implements q {
        private static final long serialVersionUID = 2845000326761540265L;
        final p<? super T> downstream;
        long emitted;
        final PublishConnection<T> parent;

        InnerSubscription(p<? super T> pVar, PublishConnection<T> publishConnection) {
            this.downstream = pVar;
            this.parent = publishConnection;
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }

        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.d(this);
                this.parent.c();
            }
        }

        public void request(long j10) {
            b.b(this, j10);
            this.parent.c();
        }
    }

    static final class PublishConnection<T> extends AtomicInteger implements io.reactivex.o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        static final InnerSubscription[] f88381a = new InnerSubscription[0];

        /* renamed from: b  reason: collision with root package name */
        static final InnerSubscription[] f88382b = new InnerSubscription[0];
        private static final long serialVersionUID = -1672047311619175801L;
        final int bufferSize;
        final AtomicBoolean connect = new AtomicBoolean();
        int consumed;
        final AtomicReference<PublishConnection<T>> current;
        volatile boolean done;
        Throwable error;
        volatile pl.o<T> queue;
        int sourceMode;
        final AtomicReference<InnerSubscription<T>[]> subscribers;
        final AtomicReference<q> upstream = new AtomicReference<>();

        PublishConnection(AtomicReference<PublishConnection<T>> atomicReference, int i10) {
            this.current = atomicReference;
            this.bufferSize = i10;
            this.subscribers = new AtomicReference<>(f88381a);
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerSubscription<T> innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                if (innerSubscriptionArr == f88382b) {
                    return false;
                }
                int length = innerSubscriptionArr.length;
                innerSubscriptionArr2 = new InnerSubscription[(length + 1)];
                System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                innerSubscriptionArr2[length] = innerSubscription;
            } while (!androidx.camera.view.o.a(this.subscribers, innerSubscriptionArr, innerSubscriptionArr2));
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean b(boolean z10, boolean z11) {
            if (!z10 || !z11) {
                return false;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                e(th2);
                return true;
            }
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.subscribers.getAndSet(f88382b)) {
                if (!innerSubscription.a()) {
                    innerSubscription.downstream.onComplete();
                }
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (getAndIncrement() == 0) {
                pl.o<T> oVar = this.queue;
                int i10 = this.consumed;
                int i11 = this.bufferSize;
                int i12 = i11 - (i11 >> 2);
                boolean z10 = this.sourceMode != 1;
                int i13 = 1;
                int i14 = i10;
                pl.o<T> oVar2 = oVar;
                int i15 = i14;
                while (true) {
                    if (oVar2 != null) {
                        InnerSubscription<T>[] innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                        long j10 = Long.MAX_VALUE;
                        boolean z11 = false;
                        for (InnerSubscription<T> innerSubscription : innerSubscriptionArr) {
                            long j11 = innerSubscription.get();
                            if (j11 != Long.MIN_VALUE) {
                                j10 = Math.min(j11 - innerSubscription.emitted, j10);
                                z11 = true;
                            }
                        }
                        long j12 = 0;
                        if (!z11) {
                            j10 = 0;
                        }
                        while (true) {
                            if (j10 == j12) {
                                break;
                            }
                            boolean z12 = this.done;
                            try {
                                T poll = oVar2.poll();
                                boolean z13 = poll == null;
                                if (!b(z12, z13)) {
                                    if (z13) {
                                        break;
                                    }
                                    for (InnerSubscription<T> innerSubscription2 : innerSubscriptionArr) {
                                        if (!innerSubscription2.a()) {
                                            innerSubscription2.downstream.onNext(poll);
                                            innerSubscription2.emitted++;
                                        }
                                    }
                                    if (z10 && (i15 = i15 + 1) == i12) {
                                        this.upstream.get().request((long) i12);
                                        i15 = 0;
                                    }
                                    j10--;
                                    if (innerSubscriptionArr != this.subscribers.get()) {
                                        break;
                                    }
                                    j12 = 0;
                                } else {
                                    return;
                                }
                            } catch (Throwable th2) {
                                Throwable th3 = th2;
                                io.reactivex.exceptions.a.b(th3);
                                this.upstream.get().cancel();
                                oVar2.clear();
                                this.done = true;
                                e(th3);
                                return;
                            }
                        }
                        if (b(this.done, oVar2.isEmpty())) {
                            return;
                        }
                    }
                    this.consumed = i15;
                    i13 = addAndGet(-i13);
                    if (i13 != 0) {
                        if (oVar2 == null) {
                            oVar2 = this.queue;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                int length = innerSubscriptionArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (innerSubscriptionArr[i10] == innerSubscription) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerSubscriptionArr2 = f88381a;
                        } else {
                            InnerSubscription[] innerSubscriptionArr3 = new InnerSubscription[(length - 1)];
                            System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i10);
                            System.arraycopy(innerSubscriptionArr, i10 + 1, innerSubscriptionArr3, i10, (length - i10) - 1);
                            innerSubscriptionArr2 = innerSubscriptionArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!androidx.camera.view.o.a(this.subscribers, innerSubscriptionArr, innerSubscriptionArr2));
        }

        public void dispose() {
            this.subscribers.getAndSet(f88382b);
            androidx.camera.view.o.a(this.current, this, (Object) null);
            SubscriptionHelper.cancel(this.upstream);
        }

        /* access modifiers changed from: package-private */
        public void e(Throwable th2) {
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.subscribers.getAndSet(f88382b)) {
                if (!innerSubscription.a()) {
                    innerSubscription.downstream.onError(th2);
                }
            }
        }

        public boolean isDisposed() {
            return this.subscribers.get() == f88382b;
        }

        public void onComplete() {
            this.done = true;
            c();
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            c();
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
                        this.done = true;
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

    public FlowablePublishAlt(o<T> oVar, int i10) {
        this.f88378b = oVar;
        this.f88379c = i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void R8(ol.g<? super io.reactivex.disposables.b> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection<T>> r0 = r4.f88380d
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection r0 = (io.reactivex.internal.operators.flowable.FlowablePublishAlt.PublishConnection) r0
            if (r0 == 0) goto L_0x0010
            boolean r1 = r0.isDisposed()
            if (r1 == 0) goto L_0x0023
        L_0x0010:
            io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection r1 = new io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection<T>> r2 = r4.f88380d
            int r3 = r4.f88379c
            r1.<init>(r2, r3)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection<T>> r2 = r4.f88380d
            boolean r0 = androidx.camera.view.o.a(r2, r0, r1)
            if (r0 != 0) goto L_0x0022
            goto L_0x0000
        L_0x0022:
            r0 = r1
        L_0x0023:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.connect
            boolean r1 = r1.get()
            r2 = 0
            if (r1 != 0) goto L_0x0036
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.connect
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)
            if (r1 == 0) goto L_0x0036
            r2 = r3
        L_0x0036:
            r5.accept(r0)     // Catch:{ all -> 0x0041 }
            if (r2 == 0) goto L_0x0040
            org.reactivestreams.o<T> r5 = r4.f88378b
            r5.subscribe(r0)
        L_0x0040:
            return
        L_0x0041:
            r5 = move-exception
            io.reactivex.exceptions.a.b(r5)
            java.lang.RuntimeException r5 = io.reactivex.internal.util.ExceptionHelper.f(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublishAlt.R8(ol.g):void");
    }

    public int b() {
        return this.f88379c;
    }

    public void d(io.reactivex.disposables.b bVar) {
        androidx.camera.view.o.a(this.f88380d, (PublishConnection) bVar, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super T> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection<T>> r0 = r4.f88380d
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection r0 = (io.reactivex.internal.operators.flowable.FlowablePublishAlt.PublishConnection) r0
            if (r0 != 0) goto L_0x001d
            io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection r1 = new io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection<T>> r2 = r4.f88380d
            int r3 = r4.f88379c
            r1.<init>(r2, r3)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublishAlt$PublishConnection<T>> r2 = r4.f88380d
            boolean r0 = androidx.camera.view.o.a(r2, r0, r1)
            if (r0 != 0) goto L_0x001c
            goto L_0x0000
        L_0x001c:
            r0 = r1
        L_0x001d:
            io.reactivex.internal.operators.flowable.FlowablePublishAlt$InnerSubscription r1 = new io.reactivex.internal.operators.flowable.FlowablePublishAlt$InnerSubscription
            r1.<init>(r5, r0)
            r5.onSubscribe(r1)
            boolean r2 = r0.a(r1)
            if (r2 == 0) goto L_0x0039
            boolean r5 = r1.a()
            if (r5 == 0) goto L_0x0035
            r0.d(r1)
            goto L_0x0038
        L_0x0035:
            r0.c()
        L_0x0038:
            return
        L_0x0039:
            java.lang.Throwable r0 = r0.error
            if (r0 == 0) goto L_0x0041
            r5.onError(r0)
            goto L_0x0044
        L_0x0041:
            r5.onComplete()
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublishAlt.l6(org.reactivestreams.p):void");
    }

    public o<T> source() {
        return this.f88378b;
    }
}
