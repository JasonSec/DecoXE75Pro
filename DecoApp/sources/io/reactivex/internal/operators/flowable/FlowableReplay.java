package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.h;

public final class FlowableReplay<T> extends io.reactivex.flowables.a<T> implements h<T>, io.reactivex.internal.disposables.c {

    /* renamed from: f  reason: collision with root package name */
    static final Callable f88418f = new b();

    /* renamed from: b  reason: collision with root package name */
    final j<T> f88419b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<ReplaySubscriber<T>> f88420c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<? extends d<T>> f88421d;

    /* renamed from: e  reason: collision with root package name */
    final o<T> f88422e;

    static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements d<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        long index;
        int size;
        Node tail;

        BoundedReplayBuffer() {
            Node node = new Node((Object) null, 0);
            this.tail = node;
            set(node);
        }

        /* access modifiers changed from: package-private */
        public final void a(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        public final void b(T t10) {
            Object e10 = e(NotificationLite.next(t10));
            long j10 = this.index + 1;
            this.index = j10;
            a(new Node(e10, j10));
            n();
        }

        /* access modifiers changed from: package-private */
        public final void c(Collection<? super T> collection) {
            Node f10 = f();
            while (true) {
                f10 = (Node) f10.get();
                if (f10 != null) {
                    Object i10 = i(f10.value);
                    if (!NotificationLite.isComplete(i10) && !NotificationLite.isError(i10)) {
                        collection.add(NotificationLite.getValue(i10));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        public final void complete() {
            Object e10 = e(NotificationLite.complete());
            long j10 = this.index + 1;
            this.index = j10;
            a(new Node(e10, j10));
            o();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0012, code lost:
            if (r15.isDisposed() == false) goto L_0x0017;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0014, code lost:
            r15.index = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0016, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
            r3 = r15.get();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
            if (r3 != Long.MAX_VALUE) goto L_0x0027;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0025, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0027, code lost:
            r0 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0028, code lost:
            r6 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r15.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
            if (r6 != null) goto L_0x003f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0032, code lost:
            r6 = f();
            r15.index = r6;
            io.reactivex.internal.util.b.a(r15.totalRequested, r6.index);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x003f, code lost:
            r9 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0042, code lost:
            if (r3 == 0) goto L_0x0087;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
            r11 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r6.get();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x004a, code lost:
            if (r11 == null) goto L_0x0087;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x004c, code lost:
            r6 = i(r11.value);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0058, code lost:
            if (io.reactivex.internal.util.NotificationLite.accept(r6, r15.child) == false) goto L_0x005d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x005a, code lost:
            r15.index = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x005c, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x005d, code lost:
            r9 = r9 + 1;
            r3 = r3 - 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0065, code lost:
            if (r15.isDisposed() == false) goto L_0x006a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0067, code lost:
            r15.index = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0069, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x006a, code lost:
            r6 = r11;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x006c, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x006d, code lost:
            io.reactivex.exceptions.a.b(r0);
            r15.index = null;
            r15.dispose();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x0079, code lost:
            if (io.reactivex.internal.util.NotificationLite.isError(r6) != false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x0081, code lost:
            r15.child.onError(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x0089, code lost:
            if (r9 == 0) goto L_0x0092;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x008b, code lost:
            r15.index = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x008d, code lost:
            if (r0 != false) goto L_0x0092;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x008f, code lost:
            r15.b(r9);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x0092, code lost:
            monitor-enter(r15);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0095, code lost:
            if (r15.missed != false) goto L_0x009b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0097, code lost:
            r15.emitting = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0099, code lost:
            monitor-exit(r15);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x009a, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x009b, code lost:
            r15.missed = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x009d, code lost:
            monitor-exit(r15);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void d(io.reactivex.internal.operators.flowable.FlowableReplay.InnerSubscription<T> r15) {
            /*
                r14 = this;
                monitor-enter(r15)
                boolean r0 = r15.emitting     // Catch:{ all -> 0x00a3 }
                r1 = 1
                if (r0 == 0) goto L_0x000a
                r15.missed = r1     // Catch:{ all -> 0x00a3 }
                monitor-exit(r15)     // Catch:{ all -> 0x00a3 }
                return
            L_0x000a:
                r15.emitting = r1     // Catch:{ all -> 0x00a3 }
                monitor-exit(r15)     // Catch:{ all -> 0x00a3 }
            L_0x000d:
                boolean r0 = r15.isDisposed()
                r2 = 0
                if (r0 == 0) goto L_0x0017
                r15.index = r2
                return
            L_0x0017:
                long r3 = r15.get()
                r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r5 = 0
                if (r0 != 0) goto L_0x0027
                r0 = r1
                goto L_0x0028
            L_0x0027:
                r0 = r5
            L_0x0028:
                java.lang.Object r6 = r15.a()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r6 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r6
                r7 = 0
                if (r6 != 0) goto L_0x003f
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r6 = r14.f()
                r15.index = r6
                java.util.concurrent.atomic.AtomicLong r9 = r15.totalRequested
                long r10 = r6.index
                io.reactivex.internal.util.b.a(r9, r10)
            L_0x003f:
                r9 = r7
            L_0x0040:
                int r11 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r11 == 0) goto L_0x0087
                java.lang.Object r11 = r6.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r11 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r11
                if (r11 == 0) goto L_0x0087
                java.lang.Object r6 = r11.value
                java.lang.Object r6 = r14.i(r6)
                org.reactivestreams.p<? super T> r12 = r15.child     // Catch:{ all -> 0x006c }
                boolean r12 = io.reactivex.internal.util.NotificationLite.accept((java.lang.Object) r6, r12)     // Catch:{ all -> 0x006c }
                if (r12 == 0) goto L_0x005d
                r15.index = r2     // Catch:{ all -> 0x006c }
                return
            L_0x005d:
                r12 = 1
                long r9 = r9 + r12
                long r3 = r3 - r12
                boolean r6 = r15.isDisposed()
                if (r6 == 0) goto L_0x006a
                r15.index = r2
                return
            L_0x006a:
                r6 = r11
                goto L_0x0040
            L_0x006c:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                r15.index = r2
                r15.dispose()
                boolean r1 = io.reactivex.internal.util.NotificationLite.isError(r6)
                if (r1 != 0) goto L_0x0086
                boolean r1 = io.reactivex.internal.util.NotificationLite.isComplete(r6)
                if (r1 != 0) goto L_0x0086
                org.reactivestreams.p<? super T> r15 = r15.child
                r15.onError(r0)
            L_0x0086:
                return
            L_0x0087:
                int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r2 == 0) goto L_0x0092
                r15.index = r6
                if (r0 != 0) goto L_0x0092
                r15.b(r9)
            L_0x0092:
                monitor-enter(r15)
                boolean r0 = r15.missed     // Catch:{ all -> 0x00a0 }
                if (r0 != 0) goto L_0x009b
                r15.emitting = r5     // Catch:{ all -> 0x00a0 }
                monitor-exit(r15)     // Catch:{ all -> 0x00a0 }
                return
            L_0x009b:
                r15.missed = r5     // Catch:{ all -> 0x00a0 }
                monitor-exit(r15)     // Catch:{ all -> 0x00a0 }
                goto L_0x000d
            L_0x00a0:
                r0 = move-exception
                monitor-exit(r15)     // Catch:{ all -> 0x00a0 }
                throw r0
            L_0x00a3:
                r0 = move-exception
                monitor-exit(r15)     // Catch:{ all -> 0x00a3 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer.d(io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
        }

        /* access modifiers changed from: package-private */
        public Object e(Object obj) {
            return obj;
        }

        public final void error(Throwable th2) {
            Object e10 = e(NotificationLite.error(th2));
            long j10 = this.index + 1;
            this.index = j10;
            a(new Node(e10, j10));
            o();
        }

        /* access modifiers changed from: package-private */
        public Node f() {
            return (Node) get();
        }

        /* access modifiers changed from: package-private */
        public boolean g() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isComplete(i(obj));
        }

        /* access modifiers changed from: package-private */
        public boolean h() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isError(i(obj));
        }

        /* access modifiers changed from: package-private */
        public Object i(Object obj) {
            return obj;
        }

        /* access modifiers changed from: package-private */
        public final void j() {
            Node node = (Node) ((Node) get()).get();
            if (node != null) {
                this.size--;
                l(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        /* access modifiers changed from: package-private */
        public final void k(int i10) {
            Node node = (Node) get();
            while (i10 > 0) {
                node = (Node) node.get();
                i10--;
                this.size--;
            }
            l(node);
            Node node2 = (Node) get();
            if (node2.get() == null) {
                this.tail = node2;
            }
        }

        /* access modifiers changed from: package-private */
        public final void l(Node node) {
            set(node);
        }

        /* access modifiers changed from: package-private */
        public final void m() {
            Node node = (Node) get();
            if (node.value != null) {
                Node node2 = new Node((Object) null, 0);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        /* access modifiers changed from: package-private */
        public void n() {
        }

        /* access modifiers changed from: package-private */
        public void o() {
            m();
        }
    }

    static final class InnerSubscription<T> extends AtomicLong implements q, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        static final long f88423a = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final p<? super T> child;
        boolean emitting;
        Object index;
        boolean missed;
        final ReplaySubscriber<T> parent;
        final AtomicLong totalRequested = new AtomicLong();

        InnerSubscription(ReplaySubscriber<T> replaySubscriber, p<? super T> pVar) {
            this.parent = replaySubscriber;
            this.child = pVar;
        }

        /* access modifiers changed from: package-private */
        public <U> U a() {
            return this.index;
        }

        public long b(long j10) {
            return io.reactivex.internal.util.b.f(this, j10);
        }

        public void cancel() {
            dispose();
        }

        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.c(this);
                this.parent.b();
                this.index = null;
            }
        }

        public boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10) && io.reactivex.internal.util.b.b(this, j10) != Long.MIN_VALUE) {
                io.reactivex.internal.util.b.a(this.totalRequested, j10);
                this.parent.b();
                this.parent.buffer.d(this);
            }
        }
    }

    static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final long index;
        final Object value;

        Node(Object obj, long j10) {
            this.value = obj;
            this.index = j10;
        }
    }

    static final class ReplaySubscriber<T> extends AtomicReference<q> implements io.reactivex.o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        static final InnerSubscription[] f88424a = new InnerSubscription[0];

        /* renamed from: b  reason: collision with root package name */
        static final InnerSubscription[] f88425b = new InnerSubscription[0];
        private static final long serialVersionUID = 7224554242710036740L;
        final d<T> buffer;
        boolean done;
        final AtomicInteger management = new AtomicInteger();
        long maxChildRequested;
        long maxUpstreamRequested;
        final AtomicBoolean shouldConnect = new AtomicBoolean();
        final AtomicReference<InnerSubscription<T>[]> subscribers = new AtomicReference<>(f88424a);

        ReplaySubscriber(d<T> dVar) {
            this.buffer = dVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerSubscription<T> innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            innerSubscription.getClass();
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                if (innerSubscriptionArr == f88425b) {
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
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0070 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r11 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r11.management
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                r0 = 1
            L_0x000a:
                boolean r1 = r11.isDisposed()
                if (r1 == 0) goto L_0x0011
                return
            L_0x0011:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription<T>[]> r1 = r11.subscribers
                java.lang.Object r1 = r1.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription[] r1 = (io.reactivex.internal.operators.flowable.FlowableReplay.InnerSubscription[]) r1
                long r2 = r11.maxChildRequested
                int r4 = r1.length
                r5 = 0
                r6 = r2
            L_0x001e:
                if (r5 >= r4) goto L_0x002f
                r8 = r1[r5]
                java.util.concurrent.atomic.AtomicLong r8 = r8.totalRequested
                long r8 = r8.get()
                long r6 = java.lang.Math.max(r6, r8)
                int r5 = r5 + 1
                goto L_0x001e
            L_0x002f:
                long r4 = r11.maxUpstreamRequested
                java.lang.Object r1 = r11.get()
                org.reactivestreams.q r1 = (org.reactivestreams.q) r1
                long r2 = r6 - r2
                r8 = 0
                int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r10 == 0) goto L_0x005c
                r11.maxChildRequested = r6
                if (r1 == 0) goto L_0x004f
                int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r6 == 0) goto L_0x004b
                r11.maxUpstreamRequested = r8
                long r4 = r4 + r2
                goto L_0x0064
            L_0x004b:
                r1.request(r2)
                goto L_0x0067
            L_0x004f:
                long r4 = r4 + r2
                int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r1 >= 0) goto L_0x0059
                r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L_0x0059:
                r11.maxUpstreamRequested = r4
                goto L_0x0067
            L_0x005c:
                int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r2 == 0) goto L_0x0067
                if (r1 == 0) goto L_0x0067
                r11.maxUpstreamRequested = r8
            L_0x0064:
                r1.request(r4)
            L_0x0067:
                java.util.concurrent.atomic.AtomicInteger r1 = r11.management
                int r0 = -r0
                int r0 = r1.addAndGet(r0)
                if (r0 != 0) goto L_0x000a
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.ReplaySubscriber.b():void");
        }

        /* access modifiers changed from: package-private */
        public void c(InnerSubscription<T> innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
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
                        } else if (innerSubscriptionArr[i10].equals(innerSubscription)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerSubscriptionArr2 = f88424a;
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
            this.subscribers.set(f88425b);
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return this.subscribers.get() == f88425b;
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                for (InnerSubscription d10 : (InnerSubscription[]) this.subscribers.getAndSet(f88425b)) {
                    this.buffer.d(d10);
                }
            }
        }

        public void onError(Throwable th2) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(th2);
                for (InnerSubscription d10 : (InnerSubscription[]) this.subscribers.getAndSet(f88425b)) {
                    this.buffer.d(d10);
                }
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                this.buffer.b(t10);
                for (InnerSubscription d10 : (InnerSubscription[]) this.subscribers.get()) {
                    this.buffer.d(d10);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this, qVar)) {
                b();
                for (InnerSubscription d10 : (InnerSubscription[]) this.subscribers.get()) {
                    this.buffer.d(d10);
                }
            }
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAge;
        final h0 scheduler;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.scheduler = h0Var;
            this.limit = i10;
            this.maxAge = j10;
            this.unit = timeUnit;
        }

        /* access modifiers changed from: package-private */
        public Object e(Object obj) {
            return new io.reactivex.schedulers.d(obj, this.scheduler.now(this.unit), this.unit);
        }

        /* access modifiers changed from: package-private */
        public Node f() {
            Node node;
            io.reactivex.schedulers.d dVar;
            long now = this.scheduler.now(this.unit) - this.maxAge;
            Node node2 = (Node) get();
            do {
                node = node2;
                node2 = (Node) node2.get();
                if (node2 == null) {
                    break;
                }
                dVar = (io.reactivex.schedulers.d) node2.value;
                if (NotificationLite.isComplete(dVar.d())) {
                    break;
                } else if (NotificationLite.isError(dVar.d())) {
                    break;
                }
            } while (dVar.a() > now);
            return node;
        }

        /* access modifiers changed from: package-private */
        public Object i(Object obj) {
            return ((io.reactivex.schedulers.d) obj).d();
        }

        /* access modifiers changed from: package-private */
        public void n() {
            Node node;
            long now = this.scheduler.now(this.unit) - this.maxAge;
            Node node2 = (Node) get();
            Node node3 = (Node) node2.get();
            int i10 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                int i11 = this.size;
                if (i11 <= this.limit || i11 <= 1) {
                    if (((io.reactivex.schedulers.d) node2.value).a() > now) {
                        break;
                    }
                    i10++;
                    this.size--;
                } else {
                    i10++;
                    this.size = i11 - 1;
                }
                node3 = (Node) node2.get();
            }
            if (i10 != 0) {
                l(node);
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:9:0x003e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void o() {
            /*
                r10 = this;
                io.reactivex.h0 r0 = r10.scheduler
                java.util.concurrent.TimeUnit r1 = r10.unit
                long r0 = r0.now(r1)
                long r2 = r10.maxAge
                long r0 = r0 - r2
                java.lang.Object r2 = r10.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r2 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r2
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r3 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r3
                r4 = 0
            L_0x0018:
                r9 = r3
                r3 = r2
                r2 = r9
                if (r2 == 0) goto L_0x003c
                int r5 = r10.size
                r6 = 1
                if (r5 <= r6) goto L_0x003c
                java.lang.Object r5 = r2.value
                io.reactivex.schedulers.d r5 = (io.reactivex.schedulers.d) r5
                long r7 = r5.a()
                int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r5 > 0) goto L_0x003c
                int r4 = r4 + 1
                int r3 = r10.size
                int r3 = r3 - r6
                r10.size = r3
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r3 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r3
                goto L_0x0018
            L_0x003c:
                if (r4 == 0) goto L_0x0041
                r10.l(r3)
            L_0x0041:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.SizeAndTimeBoundReplayBuffer.o():void");
        }
    }

    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        SizeBoundReplayBuffer(int i10) {
            this.limit = i10;
        }

        /* access modifiers changed from: package-private */
        public void n() {
            if (this.size > this.limit) {
                j();
            }
        }
    }

    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements d<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        UnboundedReplayBuffer(int i10) {
            super(i10);
        }

        public void b(T t10) {
            add(NotificationLite.next(t10));
            this.size++;
        }

        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0013, code lost:
            if (r15.isDisposed() == false) goto L_0x0016;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0016, code lost:
            r1 = r14.size;
            r2 = (java.lang.Integer) r15.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x001f, code lost:
            if (r2 == null) goto L_0x0026;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0021, code lost:
            r2 = r2.intValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
            r2 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0027, code lost:
            r4 = r15.get();
            r8 = r4;
            r10 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
            if (r8 == 0) goto L_0x0065;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0033, code lost:
            if (r2 >= r1) goto L_0x0065;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
            r12 = get(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x003d, code lost:
            if (io.reactivex.internal.util.NotificationLite.accept(r12, r0) == false) goto L_0x0040;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x003f, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0044, code lost:
            if (r15.isDisposed() == false) goto L_0x0047;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0046, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0047, code lost:
            r2 = r2 + 1;
            r8 = r8 - 1;
            r10 = r10 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x004e, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x004f, code lost:
            io.reactivex.exceptions.a.b(r1);
            r15.dispose();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0059, code lost:
            if (io.reactivex.internal.util.NotificationLite.isError(r12) != false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x0061, code lost:
            r0.onError(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0067, code lost:
            if (r10 == 0) goto L_0x007b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x0069, code lost:
            r15.index = java.lang.Integer.valueOf(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x0076, code lost:
            if (r4 == Long.MAX_VALUE) goto L_0x007b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x0078, code lost:
            r15.b(r10);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x007b, code lost:
            monitor-enter(r15);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x007e, code lost:
            if (r15.missed != false) goto L_0x0084;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x0080, code lost:
            r15.emitting = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x0082, code lost:
            monitor-exit(r15);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x0083, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x0084, code lost:
            r15.missed = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x0086, code lost:
            monitor-exit(r15);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x000d, code lost:
            r0 = r15.child;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void d(io.reactivex.internal.operators.flowable.FlowableReplay.InnerSubscription<T> r15) {
            /*
                r14 = this;
                monitor-enter(r15)
                boolean r0 = r15.emitting     // Catch:{ all -> 0x008b }
                r1 = 1
                if (r0 == 0) goto L_0x000a
                r15.missed = r1     // Catch:{ all -> 0x008b }
                monitor-exit(r15)     // Catch:{ all -> 0x008b }
                return
            L_0x000a:
                r15.emitting = r1     // Catch:{ all -> 0x008b }
                monitor-exit(r15)     // Catch:{ all -> 0x008b }
                org.reactivestreams.p<? super T> r0 = r15.child
            L_0x000f:
                boolean r1 = r15.isDisposed()
                if (r1 == 0) goto L_0x0016
                return
            L_0x0016:
                int r1 = r14.size
                java.lang.Object r2 = r15.a()
                java.lang.Integer r2 = (java.lang.Integer) r2
                r3 = 0
                if (r2 == 0) goto L_0x0026
                int r2 = r2.intValue()
                goto L_0x0027
            L_0x0026:
                r2 = r3
            L_0x0027:
                long r4 = r15.get()
                r6 = 0
                r8 = r4
                r10 = r6
            L_0x002f:
                int r12 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r12 == 0) goto L_0x0065
                if (r2 >= r1) goto L_0x0065
                java.lang.Object r12 = r14.get(r2)
                boolean r12 = io.reactivex.internal.util.NotificationLite.accept((java.lang.Object) r12, r0)     // Catch:{ all -> 0x004e }
                if (r12 == 0) goto L_0x0040
                return
            L_0x0040:
                boolean r12 = r15.isDisposed()
                if (r12 == 0) goto L_0x0047
                return
            L_0x0047:
                int r2 = r2 + 1
                r12 = 1
                long r8 = r8 - r12
                long r10 = r10 + r12
                goto L_0x002f
            L_0x004e:
                r1 = move-exception
                io.reactivex.exceptions.a.b(r1)
                r15.dispose()
                boolean r15 = io.reactivex.internal.util.NotificationLite.isError(r12)
                if (r15 != 0) goto L_0x0064
                boolean r15 = io.reactivex.internal.util.NotificationLite.isComplete(r12)
                if (r15 != 0) goto L_0x0064
                r0.onError(r1)
            L_0x0064:
                return
            L_0x0065:
                int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r1 == 0) goto L_0x007b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r15.index = r1
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r1 == 0) goto L_0x007b
                r15.b(r10)
            L_0x007b:
                monitor-enter(r15)
                boolean r1 = r15.missed     // Catch:{ all -> 0x0088 }
                if (r1 != 0) goto L_0x0084
                r15.emitting = r3     // Catch:{ all -> 0x0088 }
                monitor-exit(r15)     // Catch:{ all -> 0x0088 }
                return
            L_0x0084:
                r15.missed = r3     // Catch:{ all -> 0x0088 }
                monitor-exit(r15)     // Catch:{ all -> 0x0088 }
                goto L_0x000f
            L_0x0088:
                r0 = move-exception
                monitor-exit(r15)     // Catch:{ all -> 0x0088 }
                throw r0
            L_0x008b:
                r0 = move-exception
                monitor-exit(r15)     // Catch:{ all -> 0x008b }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.UnboundedReplayBuffer.d(io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
        }

        public void error(Throwable th2) {
            add(NotificationLite.error(th2));
            this.size++;
        }
    }

    static final class a<T> extends io.reactivex.flowables.a<T> {

        /* renamed from: b  reason: collision with root package name */
        private final io.reactivex.flowables.a<T> f88426b;

        /* renamed from: c  reason: collision with root package name */
        private final j<T> f88427c;

        a(io.reactivex.flowables.a<T> aVar, j<T> jVar) {
            this.f88426b = aVar;
            this.f88427c = jVar;
        }

        public void R8(ol.g<? super io.reactivex.disposables.b> gVar) {
            this.f88426b.R8(gVar);
        }

        /* access modifiers changed from: protected */
        public void l6(p<? super T> pVar) {
            this.f88427c.subscribe(pVar);
        }
    }

    static final class b implements Callable<Object> {
        b() {
        }

        public Object call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    static final class c<R, U> extends j<R> {

        /* renamed from: b  reason: collision with root package name */
        private final Callable<? extends io.reactivex.flowables.a<U>> f88428b;

        /* renamed from: c  reason: collision with root package name */
        private final ol.o<? super j<U>, ? extends o<R>> f88429c;

        final class a implements ol.g<io.reactivex.disposables.b> {

            /* renamed from: a  reason: collision with root package name */
            private final SubscriberResourceWrapper<R> f88430a;

            a(SubscriberResourceWrapper<R> subscriberResourceWrapper) {
                this.f88430a = subscriberResourceWrapper;
            }

            /* renamed from: a */
            public void accept(io.reactivex.disposables.b bVar) {
                this.f88430a.setResource(bVar);
            }
        }

        c(Callable<? extends io.reactivex.flowables.a<U>> callable, ol.o<? super j<U>, ? extends o<R>> oVar) {
            this.f88428b = callable;
            this.f88429c = oVar;
        }

        /* access modifiers changed from: protected */
        public void l6(p<? super R> pVar) {
            try {
                io.reactivex.flowables.a aVar = (io.reactivex.flowables.a) io.reactivex.internal.functions.a.g(this.f88428b.call(), "The connectableFactory returned null");
                try {
                    o oVar = (o) io.reactivex.internal.functions.a.g(this.f88429c.apply(aVar), "The selector returned a null Publisher");
                    SubscriberResourceWrapper subscriberResourceWrapper = new SubscriberResourceWrapper(pVar);
                    oVar.subscribe(subscriberResourceWrapper);
                    aVar.R8(new a(subscriberResourceWrapper));
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    EmptySubscription.error(th2, pVar);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                EmptySubscription.error(th3, pVar);
            }
        }
    }

    interface d<T> {
        void b(T t10);

        void complete();

        void d(InnerSubscription<T> innerSubscription);

        void error(Throwable th2);
    }

    static final class e<T> implements Callable<d<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final int f88432a;

        e(int i10) {
            this.f88432a = i10;
        }

        /* renamed from: a */
        public d<T> call() {
            return new SizeBoundReplayBuffer(this.f88432a);
        }
    }

    static final class f<T> implements o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicReference<ReplaySubscriber<T>> f88433a;

        /* renamed from: b  reason: collision with root package name */
        private final Callable<? extends d<T>> f88434b;

        f(AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends d<T>> callable) {
            this.f88433a = atomicReference;
            this.f88434b = callable;
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void subscribe(org.reactivestreams.p<? super T> r4) {
            /*
                r3 = this;
            L_0x0000:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber<T>> r0 = r3.f88433a
                java.lang.Object r0 = r0.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber r0 = (io.reactivex.internal.operators.flowable.FlowableReplay.ReplaySubscriber) r0
                if (r0 != 0) goto L_0x002b
                java.util.concurrent.Callable<? extends io.reactivex.internal.operators.flowable.FlowableReplay$d<T>> r0 = r3.f88434b     // Catch:{ all -> 0x0023 }
                java.lang.Object r0 = r0.call()     // Catch:{ all -> 0x0023 }
                io.reactivex.internal.operators.flowable.FlowableReplay$d r0 = (io.reactivex.internal.operators.flowable.FlowableReplay.d) r0     // Catch:{ all -> 0x0023 }
                io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber
                r1.<init>(r0)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber<T>> r0 = r3.f88433a
                r2 = 0
                boolean r0 = androidx.camera.view.o.a(r0, r2, r1)
                if (r0 != 0) goto L_0x0021
                goto L_0x0000
            L_0x0021:
                r0 = r1
                goto L_0x002b
            L_0x0023:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                io.reactivex.internal.subscriptions.EmptySubscription.error(r0, r4)
                return
            L_0x002b:
                io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription r1 = new io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription
                r1.<init>(r0, r4)
                r4.onSubscribe(r1)
                r0.a(r1)
                boolean r4 = r1.isDisposed()
                if (r4 == 0) goto L_0x0040
                r0.c(r1)
                return
            L_0x0040:
                r0.b()
                io.reactivex.internal.operators.flowable.FlowableReplay$d<T> r4 = r0.buffer
                r4.d(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.f.subscribe(org.reactivestreams.p):void");
        }
    }

    static final class g<T> implements Callable<d<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final int f88435a;

        /* renamed from: b  reason: collision with root package name */
        private final long f88436b;

        /* renamed from: c  reason: collision with root package name */
        private final TimeUnit f88437c;

        /* renamed from: d  reason: collision with root package name */
        private final h0 f88438d;

        g(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f88435a = i10;
            this.f88436b = j10;
            this.f88437c = timeUnit;
            this.f88438d = h0Var;
        }

        /* renamed from: a */
        public d<T> call() {
            return new SizeAndTimeBoundReplayBuffer(this.f88435a, this.f88436b, this.f88437c, this.f88438d);
        }
    }

    private FlowableReplay(o<T> oVar, j<T> jVar, AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends d<T>> callable) {
        this.f88422e = oVar;
        this.f88419b = jVar;
        this.f88420c = atomicReference;
        this.f88421d = callable;
    }

    public static <T> io.reactivex.flowables.a<T> Z8(j<T> jVar, int i10) {
        return i10 == Integer.MAX_VALUE ? d9(jVar) : c9(jVar, new e(i10));
    }

    public static <T> io.reactivex.flowables.a<T> a9(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        return b9(jVar, j10, timeUnit, h0Var, Integer.MAX_VALUE);
    }

    public static <T> io.reactivex.flowables.a<T> b9(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
        return c9(jVar, new g(i10, j10, timeUnit, h0Var));
    }

    static <T> io.reactivex.flowables.a<T> c9(j<T> jVar, Callable<? extends d<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.T(new FlowableReplay(new f(atomicReference, callable), jVar, atomicReference, callable));
    }

    public static <T> io.reactivex.flowables.a<T> d9(j<? extends T> jVar) {
        return c9(jVar, f88418f);
    }

    public static <U, R> j<R> e9(Callable<? extends io.reactivex.flowables.a<U>> callable, ol.o<? super j<U>, ? extends o<R>> oVar) {
        return new c(callable, oVar);
    }

    public static <T> io.reactivex.flowables.a<T> f9(io.reactivex.flowables.a<T> aVar, h0 h0Var) {
        return io.reactivex.plugins.a.T(new a(aVar, aVar.m4(h0Var)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void R8(ol.g<? super io.reactivex.disposables.b> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber<T>> r0 = r4.f88420c
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber r0 = (io.reactivex.internal.operators.flowable.FlowableReplay.ReplaySubscriber) r0
            if (r0 == 0) goto L_0x0010
            boolean r1 = r0.isDisposed()
            if (r1 == 0) goto L_0x0027
        L_0x0010:
            java.util.concurrent.Callable<? extends io.reactivex.internal.operators.flowable.FlowableReplay$d<T>> r1 = r4.f88421d     // Catch:{ all -> 0x0057 }
            java.lang.Object r1 = r1.call()     // Catch:{ all -> 0x0057 }
            io.reactivex.internal.operators.flowable.FlowableReplay$d r1 = (io.reactivex.internal.operators.flowable.FlowableReplay.d) r1     // Catch:{ all -> 0x0057 }
            io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber r2 = new io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber
            r2.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber<T>> r1 = r4.f88420c
            boolean r0 = androidx.camera.view.o.a(r1, r0, r2)
            if (r0 != 0) goto L_0x0026
            goto L_0x0000
        L_0x0026:
            r0 = r2
        L_0x0027:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.shouldConnect
            boolean r1 = r1.get()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x003b
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.shouldConnect
            boolean r1 = r1.compareAndSet(r3, r2)
            if (r1 == 0) goto L_0x003b
            r1 = r2
            goto L_0x003c
        L_0x003b:
            r1 = r3
        L_0x003c:
            r5.accept(r0)     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0046
            io.reactivex.j<T> r5 = r4.f88419b
            r5.k6(r0)
        L_0x0046:
            return
        L_0x0047:
            r5 = move-exception
            if (r1 == 0) goto L_0x004f
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.shouldConnect
            r0.compareAndSet(r2, r3)
        L_0x004f:
            io.reactivex.exceptions.a.b(r5)
            java.lang.RuntimeException r5 = io.reactivex.internal.util.ExceptionHelper.f(r5)
            throw r5
        L_0x0057:
            r5 = move-exception
            io.reactivex.exceptions.a.b(r5)
            java.lang.RuntimeException r5 = io.reactivex.internal.util.ExceptionHelper.f(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.R8(ol.g):void");
    }

    public void d(io.reactivex.disposables.b bVar) {
        androidx.camera.view.o.a(this.f88420c, (ReplaySubscriber) bVar, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88422e.subscribe(pVar);
    }

    public o<T> source() {
        return this.f88419b;
    }
}
