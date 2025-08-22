package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplaySubject<T> extends c<T> {

    /* renamed from: d  reason: collision with root package name */
    static final ReplayDisposable[] f90538d = new ReplayDisposable[0];

    /* renamed from: e  reason: collision with root package name */
    static final ReplayDisposable[] f90539e = new ReplayDisposable[0];

    /* renamed from: f  reason: collision with root package name */
    private static final Object[] f90540f = new Object[0];

    /* renamed from: a  reason: collision with root package name */
    final a<T> f90541a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<ReplayDisposable<T>[]> f90542b = new AtomicReference<>(f90538d);

    /* renamed from: c  reason: collision with root package name */
    boolean f90543c;

    static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        Node(T t10) {
            this.value = t10;
        }
    }

    static final class ReplayDisposable<T> extends AtomicInteger implements b {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final g0<? super T> downstream;
        Object index;
        final ReplaySubject<T> state;

        ReplayDisposable(g0<? super T> g0Var, ReplaySubject<T> replaySubject) {
            this.downstream = g0Var;
            this.state = replaySubject;
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.x(this);
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements a<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        volatile boolean done;
        volatile TimedNode<Object> head;
        final long maxAge;
        final int maxSize;
        final h0 scheduler;
        int size;
        TimedNode<Object> tail;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.maxSize = io.reactivex.internal.functions.a.h(i10, "maxSize");
            this.maxAge = io.reactivex.internal.functions.a.i(j10, "maxAge");
            this.unit = (TimeUnit) io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
            this.scheduler = (h0) io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
            TimedNode<Object> timedNode = new TimedNode<>(null, 0);
            this.tail = timedNode;
            this.head = timedNode;
        }

        public void a() {
            TimedNode<Object> timedNode = this.head;
            if (timedNode.value != null) {
                TimedNode<Object> timedNode2 = new TimedNode<>(null, 0);
                timedNode2.lazySet(timedNode.get());
                this.head = timedNode2;
            }
        }

        public void add(T t10) {
            TimedNode<Object> timedNode = new TimedNode<>(t10, this.scheduler.now(this.unit));
            TimedNode<Object> timedNode2 = this.tail;
            this.tail = timedNode;
            this.size++;
            timedNode2.set(timedNode);
            g();
        }

        public void b(Object obj) {
            TimedNode<Object> timedNode = new TimedNode<>(obj, Long.MAX_VALUE);
            TimedNode<Object> timedNode2 = this.tail;
            this.tail = timedNode;
            this.size++;
            timedNode2.lazySet(timedNode);
            h();
            this.done = true;
        }

        public T[] c(T[] tArr) {
            TimedNode<Object> e10 = e();
            int f10 = f(e10);
            if (f10 != 0) {
                if (tArr.length < f10) {
                    tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), f10);
                }
                for (int i10 = 0; i10 != f10; i10++) {
                    e10 = (TimedNode) e10.get();
                    tArr[i10] = e10.value;
                }
                if (tArr.length > f10) {
                    tArr[f10] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        public void d(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                g0<? super T> g0Var = replayDisposable.downstream;
                TimedNode<Object> timedNode = (TimedNode) replayDisposable.index;
                if (timedNode == null) {
                    timedNode = e();
                }
                int i10 = 1;
                while (!replayDisposable.cancelled) {
                    while (!replayDisposable.cancelled) {
                        TimedNode<Object> timedNode2 = (TimedNode) timedNode.get();
                        if (timedNode2 != null) {
                            T t10 = timedNode2.value;
                            if (!this.done || timedNode2.get() != null) {
                                g0Var.onNext(t10);
                                timedNode = timedNode2;
                            } else {
                                if (NotificationLite.isComplete(t10)) {
                                    g0Var.onComplete();
                                } else {
                                    g0Var.onError(NotificationLite.getError(t10));
                                }
                                replayDisposable.index = null;
                                replayDisposable.cancelled = true;
                                return;
                            }
                        } else if (timedNode.get() == null) {
                            replayDisposable.index = timedNode;
                            i10 = replayDisposable.addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        }
                    }
                    replayDisposable.index = null;
                    return;
                }
                replayDisposable.index = null;
            }
        }

        /* access modifiers changed from: package-private */
        public TimedNode<Object> e() {
            TimedNode<Object> timedNode;
            TimedNode<Object> timedNode2 = this.head;
            long now = this.scheduler.now(this.unit) - this.maxAge;
            do {
                timedNode = timedNode2;
                timedNode2 = (TimedNode) timedNode2.get();
                if (timedNode2 == null || timedNode2.time > now) {
                    return timedNode;
                }
                timedNode = timedNode2;
                timedNode2 = (TimedNode) timedNode2.get();
                break;
            } while (timedNode2.time > now);
            return timedNode;
        }

        /* access modifiers changed from: package-private */
        public int f(TimedNode<Object> timedNode) {
            int i10 = 0;
            while (i10 != Integer.MAX_VALUE) {
                TimedNode<Object> timedNode2 = (TimedNode) timedNode.get();
                if (timedNode2 == null) {
                    T t10 = timedNode.value;
                    return (NotificationLite.isComplete(t10) || NotificationLite.isError(t10)) ? i10 - 1 : i10;
                }
                i10++;
                timedNode = timedNode2;
            }
            return i10;
        }

        /* access modifiers changed from: package-private */
        public void g() {
            TimedNode<Object> timedNode;
            int i10 = this.size;
            if (i10 > this.maxSize) {
                this.size = i10 - 1;
                this.head = (TimedNode) this.head.get();
            }
            long now = this.scheduler.now(this.unit) - this.maxAge;
            TimedNode<Object> timedNode2 = this.head;
            while (this.size > 1 && (timedNode = (TimedNode) timedNode2.get()) != null && timedNode.time <= now) {
                this.size--;
                timedNode2 = timedNode;
            }
            this.head = timedNode2;
        }

        @Nullable
        public T getValue() {
            T t10;
            TimedNode<Object> timedNode = this.head;
            TimedNode<Object> timedNode2 = null;
            while (true) {
                TimedNode<Object> timedNode3 = (TimedNode) timedNode.get();
                if (timedNode3 == null) {
                    break;
                }
                timedNode2 = timedNode;
                timedNode = timedNode3;
            }
            if (timedNode.time >= this.scheduler.now(this.unit) - this.maxAge && (t10 = timedNode.value) != null) {
                return (NotificationLite.isComplete(t10) || NotificationLite.isError(t10)) ? timedNode2.value : t10;
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0025, code lost:
            r0.lazySet(r2.get());
            r10.head = r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void h() {
            /*
                r10 = this;
                io.reactivex.h0 r0 = r10.scheduler
                java.util.concurrent.TimeUnit r1 = r10.unit
                long r0 = r0.now(r1)
                long r2 = r10.maxAge
                long r0 = r0 - r2
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r2 = r10.head
            L_0x000d:
                java.lang.Object r3 = r2.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3
                java.lang.Object r4 = r3.get()
                r5 = 0
                r7 = 0
                if (r4 != 0) goto L_0x0032
                T r0 = r2.value
                if (r0 == 0) goto L_0x002f
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = new io.reactivex.subjects.ReplaySubject$TimedNode
                r0.<init>(r7, r5)
            L_0x0025:
                java.lang.Object r1 = r2.get()
                r0.lazySet(r1)
                r10.head = r0
                goto L_0x0042
            L_0x002f:
                r10.head = r2
                goto L_0x0042
            L_0x0032:
                long r8 = r3.time
                int r4 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r4 <= 0) goto L_0x0043
                T r0 = r2.value
                if (r0 == 0) goto L_0x002f
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = new io.reactivex.subjects.ReplaySubject$TimedNode
                r0.<init>(r7, r5)
                goto L_0x0025
            L_0x0042:
                return
            L_0x0043:
                r2 = r3
                goto L_0x000d
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.h():void");
        }

        public int size() {
            return f(e());
        }
    }

    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements a<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        volatile boolean done;
        volatile Node<Object> head;
        final int maxSize;
        int size;
        Node<Object> tail;

        SizeBoundReplayBuffer(int i10) {
            this.maxSize = io.reactivex.internal.functions.a.h(i10, "maxSize");
            Node<Object> node = new Node<>(null);
            this.tail = node;
            this.head = node;
        }

        public void a() {
            Node<Object> node = this.head;
            if (node.value != null) {
                Node<Object> node2 = new Node<>(null);
                node2.lazySet(node.get());
                this.head = node2;
            }
        }

        public void add(T t10) {
            Node<Object> node = new Node<>(t10);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.set(node);
            e();
        }

        public void b(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.lazySet(node);
            a();
            this.done = true;
        }

        public T[] c(T[] tArr) {
            Node<Object> node = this.head;
            int size2 = size();
            if (size2 != 0) {
                if (tArr.length < size2) {
                    tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size2);
                }
                for (int i10 = 0; i10 != size2; i10++) {
                    node = (Node) node.get();
                    tArr[i10] = node.value;
                }
                if (tArr.length > size2) {
                    tArr[size2] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        public void d(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                g0<? super T> g0Var = replayDisposable.downstream;
                Node<Object> node = (Node) replayDisposable.index;
                if (node == null) {
                    node = this.head;
                }
                int i10 = 1;
                while (!replayDisposable.cancelled) {
                    Node<Object> node2 = (Node) node.get();
                    if (node2 != null) {
                        T t10 = node2.value;
                        if (!this.done || node2.get() != null) {
                            g0Var.onNext(t10);
                            node = node2;
                        } else {
                            if (NotificationLite.isComplete(t10)) {
                                g0Var.onComplete();
                            } else {
                                g0Var.onError(NotificationLite.getError(t10));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                    } else if (node.get() != null) {
                        continue;
                    } else {
                        replayDisposable.index = node;
                        i10 = replayDisposable.addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10 = this.size;
            if (i10 > this.maxSize) {
                this.size = i10 - 1;
                this.head = (Node) this.head.get();
            }
        }

        @Nullable
        public T getValue() {
            Node<Object> node = this.head;
            Node<Object> node2 = null;
            while (true) {
                Node<Object> node3 = (Node) node.get();
                if (node3 == null) {
                    break;
                }
                node2 = node;
                node = node3;
            }
            T t10 = node.value;
            if (t10 == null) {
                return null;
            }
            return (NotificationLite.isComplete(t10) || NotificationLite.isError(t10)) ? node2.value : t10;
        }

        public int size() {
            Node<Object> node = this.head;
            int i10 = 0;
            while (i10 != Integer.MAX_VALUE) {
                Node<Object> node2 = (Node) node.get();
                if (node2 == null) {
                    T t10 = node.value;
                    return (NotificationLite.isComplete(t10) || NotificationLite.isError(t10)) ? i10 - 1 : i10;
                }
                i10++;
                node = node2;
            }
            return i10;
        }
    }

    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        TimedNode(T t10, long j10) {
            this.value = t10;
            this.time = j10;
        }
    }

    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements a<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        UnboundedReplayBuffer(int i10) {
            this.buffer = new ArrayList(io.reactivex.internal.functions.a.h(i10, "capacityHint"));
        }

        public void a() {
        }

        public void add(T t10) {
            this.buffer.add(t10);
            this.size++;
        }

        public void b(Object obj) {
            this.buffer.add(obj);
            a();
            this.size++;
            this.done = true;
        }

        public T[] c(T[] tArr) {
            int i10 = this.size;
            if (i10 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List list = this.buffer;
            Object obj = list.get(i10 - 1);
            if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && i10 - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < i10) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10);
            }
            for (int i11 = 0; i11 < i10; i11++) {
                tArr[i11] = list.get(i11);
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }

        public void d(ReplayDisposable<T> replayDisposable) {
            int i10;
            int i11;
            if (replayDisposable.getAndIncrement() == 0) {
                List<Object> list = this.buffer;
                g0<? super T> g0Var = replayDisposable.downstream;
                Integer num = (Integer) replayDisposable.index;
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 0;
                    replayDisposable.index = 0;
                }
                int i12 = 1;
                while (!replayDisposable.cancelled) {
                    int i13 = this.size;
                    while (i13 != i10) {
                        if (replayDisposable.cancelled) {
                            replayDisposable.index = null;
                            return;
                        }
                        Object obj = list.get(i10);
                        if (this.done && (i11 = i10 + 1) == i13 && i11 == (i13 = this.size)) {
                            if (NotificationLite.isComplete(obj)) {
                                g0Var.onComplete();
                            } else {
                                g0Var.onError(NotificationLite.getError(obj));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                        g0Var.onNext(obj);
                        i10++;
                    }
                    if (i10 == this.size) {
                        replayDisposable.index = Integer.valueOf(i10);
                        i12 = replayDisposable.addAndGet(-i12);
                        if (i12 == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        @Nullable
        public T getValue() {
            int i10 = this.size;
            if (i10 == 0) {
                return null;
            }
            List<Object> list = this.buffer;
            T t10 = list.get(i10 - 1);
            if (!NotificationLite.isComplete(t10) && !NotificationLite.isError(t10)) {
                return t10;
            }
            if (i10 == 1) {
                return null;
            }
            return list.get(i10 - 2);
        }

        public int size() {
            int i10 = this.size;
            if (i10 == 0) {
                return 0;
            }
            int i11 = i10 - 1;
            Object obj = this.buffer.get(i11);
            return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i11 : i10;
        }
    }

    interface a<T> {
        void a();

        void add(T t10);

        void b(Object obj);

        T[] c(T[] tArr);

        boolean compareAndSet(Object obj, Object obj2);

        void d(ReplayDisposable<T> replayDisposable);

        Object get();

        @Nullable
        T getValue();

        int size();
    }

    ReplaySubject(a<T> aVar) {
        this.f90541a = aVar;
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> m() {
        return new ReplaySubject<>(new UnboundedReplayBuffer(16));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> n(int i10) {
        return new ReplaySubject<>(new UnboundedReplayBuffer(i10));
    }

    static <T> ReplaySubject<T> o() {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> p(int i10) {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(i10));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> q(long j10, TimeUnit timeUnit, h0 h0Var) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> r(long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(i10, j10, timeUnit, h0Var));
    }

    @Nullable
    public Throwable f() {
        Object obj = this.f90541a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public boolean g() {
        return NotificationLite.isComplete(this.f90541a.get());
    }

    public boolean h() {
        return ((ReplayDisposable[]) this.f90542b.get()).length != 0;
    }

    public boolean i() {
        return NotificationLite.isError(this.f90541a.get());
    }

    /* access modifiers changed from: package-private */
    public boolean k(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = (ReplayDisposable[]) this.f90542b.get();
            if (replayDisposableArr == f90539e) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[(length + 1)];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!o.a(this.f90542b, replayDisposableArr, replayDisposableArr2));
        return true;
    }

    public void l() {
        this.f90541a.a();
    }

    public void onComplete() {
        if (!this.f90543c) {
            this.f90543c = true;
            Object complete = NotificationLite.complete();
            a<T> aVar = this.f90541a;
            aVar.b(complete);
            for (ReplayDisposable d10 : z(complete)) {
                aVar.d(d10);
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90543c) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90543c = true;
        Object error = NotificationLite.error(th2);
        a<T> aVar = this.f90541a;
        aVar.b(error);
        for (ReplayDisposable d10 : z(error)) {
            aVar.d(d10);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f90543c) {
            a<T> aVar = this.f90541a;
            aVar.add(t10);
            for (ReplayDisposable d10 : (ReplayDisposable[]) this.f90542b.get()) {
                aVar.d(d10);
            }
        }
    }

    public void onSubscribe(b bVar) {
        if (this.f90543c) {
            bVar.dispose();
        }
    }

    @Nullable
    public T s() {
        return this.f90541a.getValue();
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        ReplayDisposable replayDisposable = new ReplayDisposable(g0Var, this);
        g0Var.onSubscribe(replayDisposable);
        if (replayDisposable.cancelled) {
            return;
        }
        if (!k(replayDisposable) || !replayDisposable.cancelled) {
            this.f90541a.d(replayDisposable);
        } else {
            x(replayDisposable);
        }
    }

    public Object[] t() {
        Object[] objArr = f90540f;
        Object[] u10 = u(objArr);
        return u10 == objArr ? new Object[0] : u10;
    }

    public T[] u(T[] tArr) {
        return this.f90541a.c(tArr);
    }

    public boolean v() {
        return this.f90541a.size() != 0;
    }

    /* access modifiers changed from: package-private */
    public int w() {
        return ((ReplayDisposable[]) this.f90542b.get()).length;
    }

    /* access modifiers changed from: package-private */
    public void x(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = (ReplayDisposable[]) this.f90542b.get();
            if (replayDisposableArr != f90539e && replayDisposableArr != f90538d) {
                int length = replayDisposableArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (replayDisposableArr[i10] == replayDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        replayDisposableArr2 = f90538d;
                    } else {
                        ReplayDisposable[] replayDisposableArr3 = new ReplayDisposable[(length - 1)];
                        System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i10);
                        System.arraycopy(replayDisposableArr, i10 + 1, replayDisposableArr3, i10, (length - i10) - 1);
                        replayDisposableArr2 = replayDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90542b, replayDisposableArr, replayDisposableArr2));
    }

    /* access modifiers changed from: package-private */
    public int y() {
        return this.f90541a.size();
    }

    /* access modifiers changed from: package-private */
    public ReplayDisposable<T>[] z(Object obj) {
        return this.f90541a.compareAndSet((Object) null, obj) ? (ReplayDisposable[]) this.f90542b.getAndSet(f90539e) : f90539e;
    }
}
