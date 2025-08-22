package io.reactivex.processors;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.h0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class ReplayProcessor<T> extends a<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final Object[] f90455e = new Object[0];

    /* renamed from: f  reason: collision with root package name */
    static final ReplaySubscription[] f90456f = new ReplaySubscription[0];

    /* renamed from: g  reason: collision with root package name */
    static final ReplaySubscription[] f90457g = new ReplaySubscription[0];

    /* renamed from: b  reason: collision with root package name */
    final a<T> f90458b;

    /* renamed from: c  reason: collision with root package name */
    boolean f90459c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicReference<ReplaySubscription<T>[]> f90460d = new AtomicReference<>(f90456f);

    static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        Node(T t10) {
            this.value = t10;
        }
    }

    static final class ReplaySubscription<T> extends AtomicInteger implements q {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final p<? super T> downstream;
        long emitted;
        Object index;
        final AtomicLong requested = new AtomicLong();
        final ReplayProcessor<T> state;

        ReplaySubscription(p<? super T> pVar, ReplayProcessor<T> replayProcessor) {
            this.downstream = pVar;
            this.state = replayProcessor;
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.e9(this);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this.requested, j10);
                this.state.f90458b.d(this);
            }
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

    interface a<T> {
        void a();

        void b(T t10);

        T[] c(T[] tArr);

        void complete();

        void d(ReplaySubscription<T> replaySubscription);

        void error(Throwable th2);

        Throwable g();

        @Nullable
        T getValue();

        boolean isDone();

        int size();
    }

    static final class b<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        final int f90461a;

        /* renamed from: b  reason: collision with root package name */
        final long f90462b;

        /* renamed from: c  reason: collision with root package name */
        final TimeUnit f90463c;

        /* renamed from: d  reason: collision with root package name */
        final h0 f90464d;

        /* renamed from: e  reason: collision with root package name */
        int f90465e;

        /* renamed from: f  reason: collision with root package name */
        volatile TimedNode<T> f90466f;

        /* renamed from: g  reason: collision with root package name */
        TimedNode<T> f90467g;

        /* renamed from: h  reason: collision with root package name */
        Throwable f90468h;

        /* renamed from: i  reason: collision with root package name */
        volatile boolean f90469i;

        b(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f90461a = io.reactivex.internal.functions.a.h(i10, "maxSize");
            this.f90462b = io.reactivex.internal.functions.a.i(j10, "maxAge");
            this.f90463c = (TimeUnit) io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
            this.f90464d = (h0) io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
            TimedNode<T> timedNode = new TimedNode<>(null, 0);
            this.f90467g = timedNode;
            this.f90466f = timedNode;
        }

        public void a() {
            if (this.f90466f.value != null) {
                TimedNode<T> timedNode = new TimedNode<>(null, 0);
                timedNode.lazySet(this.f90466f.get());
                this.f90466f = timedNode;
            }
        }

        public void b(T t10) {
            TimedNode<T> timedNode = new TimedNode<>(t10, this.f90464d.now(this.f90463c));
            TimedNode<T> timedNode2 = this.f90467g;
            this.f90467g = timedNode;
            this.f90465e++;
            timedNode2.set(timedNode);
            h();
        }

        public T[] c(T[] tArr) {
            TimedNode e10 = e();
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

        public void complete() {
            i();
            this.f90469i = true;
        }

        public void d(ReplaySubscription<T> replaySubscription) {
            int i10;
            if (replaySubscription.getAndIncrement() == 0) {
                p<? super T> pVar = replaySubscription.downstream;
                TimedNode timedNode = (TimedNode) replaySubscription.index;
                if (timedNode == null) {
                    timedNode = e();
                }
                long j10 = replaySubscription.emitted;
                int i11 = 1;
                do {
                    long j11 = replaySubscription.requested.get();
                    while (true) {
                        i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        } else if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else {
                            boolean z10 = this.f90469i;
                            TimedNode timedNode2 = (TimedNode) timedNode.get();
                            boolean z11 = timedNode2 == null;
                            if (z10 && z11) {
                                replaySubscription.index = null;
                                replaySubscription.cancelled = true;
                                Throwable th2 = this.f90468h;
                                if (th2 == null) {
                                    pVar.onComplete();
                                    return;
                                } else {
                                    pVar.onError(th2);
                                    return;
                                }
                            } else if (z11) {
                                break;
                            } else {
                                pVar.onNext(timedNode2.value);
                                j10++;
                                timedNode = timedNode2;
                            }
                        }
                    }
                    if (i10 == 0) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else if (this.f90469i && timedNode.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th3 = this.f90468h;
                            if (th3 == null) {
                                pVar.onComplete();
                                return;
                            } else {
                                pVar.onError(th3);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = timedNode;
                    replaySubscription.emitted = j10;
                    i11 = replaySubscription.addAndGet(-i11);
                } while (i11 != 0);
            }
        }

        /* access modifiers changed from: package-private */
        public TimedNode<T> e() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f90466f;
            long now = this.f90464d.now(this.f90463c) - this.f90462b;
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

        public void error(Throwable th2) {
            i();
            this.f90468h = th2;
            this.f90469i = true;
        }

        /* access modifiers changed from: package-private */
        public int f(TimedNode<T> timedNode) {
            int i10 = 0;
            while (i10 != Integer.MAX_VALUE && (timedNode = (TimedNode) timedNode.get()) != null) {
                i10++;
            }
            return i10;
        }

        public Throwable g() {
            return this.f90468h;
        }

        @Nullable
        public T getValue() {
            TimedNode<T> timedNode = this.f90466f;
            while (true) {
                TimedNode<T> timedNode2 = (TimedNode) timedNode.get();
                if (timedNode2 == null) {
                    break;
                }
                timedNode = timedNode2;
            }
            if (timedNode.time < this.f90464d.now(this.f90463c) - this.f90462b) {
                return null;
            }
            return timedNode.value;
        }

        /* access modifiers changed from: package-private */
        public void h() {
            TimedNode<T> timedNode;
            int i10 = this.f90465e;
            if (i10 > this.f90461a) {
                this.f90465e = i10 - 1;
                this.f90466f = (TimedNode) this.f90466f.get();
            }
            long now = this.f90464d.now(this.f90463c) - this.f90462b;
            TimedNode<T> timedNode2 = this.f90466f;
            while (this.f90465e > 1 && (timedNode = (TimedNode) timedNode2.get()) != null && timedNode.time <= now) {
                this.f90465e--;
                timedNode2 = timedNode;
            }
            this.f90466f = timedNode2;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
            r9.f90466f = r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void i() {
            /*
                r9 = this;
                io.reactivex.h0 r0 = r9.f90464d
                java.util.concurrent.TimeUnit r1 = r9.f90463c
                long r0 = r0.now(r1)
                long r2 = r9.f90462b
                long r0 = r0 - r2
                io.reactivex.processors.ReplayProcessor$TimedNode<T> r2 = r9.f90466f
            L_0x000d:
                java.lang.Object r3 = r2.get()
                io.reactivex.processors.ReplayProcessor$TimedNode r3 = (io.reactivex.processors.ReplayProcessor.TimedNode) r3
                r4 = 0
                r6 = 0
                if (r3 != 0) goto L_0x0027
                T r0 = r2.value
                if (r0 == 0) goto L_0x0024
                io.reactivex.processors.ReplayProcessor$TimedNode r0 = new io.reactivex.processors.ReplayProcessor$TimedNode
                r0.<init>(r6, r4)
            L_0x0021:
                r9.f90466f = r0
                goto L_0x003e
            L_0x0024:
                r9.f90466f = r2
                goto L_0x003e
            L_0x0027:
                long r7 = r3.time
                int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r7 <= 0) goto L_0x003f
                T r0 = r2.value
                if (r0 == 0) goto L_0x0024
                io.reactivex.processors.ReplayProcessor$TimedNode r0 = new io.reactivex.processors.ReplayProcessor$TimedNode
                r0.<init>(r6, r4)
                java.lang.Object r1 = r2.get()
                r0.lazySet(r1)
                goto L_0x0021
            L_0x003e:
                return
            L_0x003f:
                r2 = r3
                goto L_0x000d
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.ReplayProcessor.b.i():void");
        }

        public boolean isDone() {
            return this.f90469i;
        }

        public int size() {
            return f(e());
        }
    }

    static final class c<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        final int f90470a;

        /* renamed from: b  reason: collision with root package name */
        int f90471b;

        /* renamed from: c  reason: collision with root package name */
        volatile Node<T> f90472c;

        /* renamed from: d  reason: collision with root package name */
        Node<T> f90473d;

        /* renamed from: e  reason: collision with root package name */
        Throwable f90474e;

        /* renamed from: f  reason: collision with root package name */
        volatile boolean f90475f;

        c(int i10) {
            this.f90470a = io.reactivex.internal.functions.a.h(i10, "maxSize");
            Node<T> node = new Node<>(null);
            this.f90473d = node;
            this.f90472c = node;
        }

        public void a() {
            if (this.f90472c.value != null) {
                Node<T> node = new Node<>(null);
                node.lazySet(this.f90472c.get());
                this.f90472c = node;
            }
        }

        public void b(T t10) {
            Node<T> node = new Node<>(t10);
            Node<T> node2 = this.f90473d;
            this.f90473d = node;
            this.f90471b++;
            node2.set(node);
            e();
        }

        public T[] c(T[] tArr) {
            Node<T> node = this.f90472c;
            Node<T> node2 = node;
            int i10 = 0;
            while (true) {
                node2 = (Node) node2.get();
                if (node2 == null) {
                    break;
                }
                i10++;
            }
            if (tArr.length < i10) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10);
            }
            for (int i11 = 0; i11 < i10; i11++) {
                node = (Node) node.get();
                tArr[i11] = node.value;
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }

        public void complete() {
            a();
            this.f90475f = true;
        }

        public void d(ReplaySubscription<T> replaySubscription) {
            int i10;
            if (replaySubscription.getAndIncrement() == 0) {
                p<? super T> pVar = replaySubscription.downstream;
                Node<T> node = (Node) replaySubscription.index;
                if (node == null) {
                    node = this.f90472c;
                }
                long j10 = replaySubscription.emitted;
                int i11 = 1;
                do {
                    long j11 = replaySubscription.requested.get();
                    while (true) {
                        i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        } else if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else {
                            boolean z10 = this.f90475f;
                            Node<T> node2 = (Node) node.get();
                            boolean z11 = node2 == null;
                            if (z10 && z11) {
                                replaySubscription.index = null;
                                replaySubscription.cancelled = true;
                                Throwable th2 = this.f90474e;
                                if (th2 == null) {
                                    pVar.onComplete();
                                    return;
                                } else {
                                    pVar.onError(th2);
                                    return;
                                }
                            } else if (z11) {
                                break;
                            } else {
                                pVar.onNext(node2.value);
                                j10++;
                                node = node2;
                            }
                        }
                    }
                    if (i10 == 0) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else if (this.f90475f && node.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th3 = this.f90474e;
                            if (th3 == null) {
                                pVar.onComplete();
                                return;
                            } else {
                                pVar.onError(th3);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = node;
                    replaySubscription.emitted = j10;
                    i11 = replaySubscription.addAndGet(-i11);
                } while (i11 != 0);
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10 = this.f90471b;
            if (i10 > this.f90470a) {
                this.f90471b = i10 - 1;
                this.f90472c = (Node) this.f90472c.get();
            }
        }

        public void error(Throwable th2) {
            this.f90474e = th2;
            a();
            this.f90475f = true;
        }

        public Throwable g() {
            return this.f90474e;
        }

        public T getValue() {
            Node<T> node = this.f90472c;
            while (true) {
                Node<T> node2 = (Node) node.get();
                if (node2 == null) {
                    return node.value;
                }
                node = node2;
            }
        }

        public boolean isDone() {
            return this.f90475f;
        }

        public int size() {
            Node<T> node = this.f90472c;
            int i10 = 0;
            while (i10 != Integer.MAX_VALUE && (node = (Node) node.get()) != null) {
                i10++;
            }
            return i10;
        }
    }

    static final class d<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        final List<T> f90476a;

        /* renamed from: b  reason: collision with root package name */
        Throwable f90477b;

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f90478c;

        /* renamed from: d  reason: collision with root package name */
        volatile int f90479d;

        d(int i10) {
            this.f90476a = new ArrayList(io.reactivex.internal.functions.a.h(i10, "capacityHint"));
        }

        public void a() {
        }

        public void b(T t10) {
            this.f90476a.add(t10);
            this.f90479d++;
        }

        public T[] c(T[] tArr) {
            int i10 = this.f90479d;
            if (i10 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<T> list = this.f90476a;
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

        public void complete() {
            this.f90478c = true;
        }

        public void d(ReplaySubscription<T> replaySubscription) {
            int i10;
            int i11;
            if (replaySubscription.getAndIncrement() == 0) {
                List<T> list = this.f90476a;
                p<? super T> pVar = replaySubscription.downstream;
                Integer num = (Integer) replaySubscription.index;
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 0;
                    replaySubscription.index = 0;
                }
                long j10 = replaySubscription.emitted;
                int i12 = 1;
                do {
                    long j11 = replaySubscription.requested.get();
                    while (true) {
                        i11 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                        if (i11 == 0) {
                            break;
                        } else if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else {
                            boolean z10 = this.f90478c;
                            int i13 = this.f90479d;
                            if (z10 && i10 == i13) {
                                replaySubscription.index = null;
                                replaySubscription.cancelled = true;
                                Throwable th2 = this.f90477b;
                                if (th2 == null) {
                                    pVar.onComplete();
                                    return;
                                } else {
                                    pVar.onError(th2);
                                    return;
                                }
                            } else if (i10 == i13) {
                                break;
                            } else {
                                pVar.onNext(list.get(i10));
                                i10++;
                                j10++;
                            }
                        }
                    }
                    if (i11 == 0) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z11 = this.f90478c;
                        int i14 = this.f90479d;
                        if (z11 && i10 == i14) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th3 = this.f90477b;
                            if (th3 == null) {
                                pVar.onComplete();
                                return;
                            } else {
                                pVar.onError(th3);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = Integer.valueOf(i10);
                    replaySubscription.emitted = j10;
                    i12 = replaySubscription.addAndGet(-i12);
                } while (i12 != 0);
            }
        }

        public void error(Throwable th2) {
            this.f90477b = th2;
            this.f90478c = true;
        }

        public Throwable g() {
            return this.f90477b;
        }

        @Nullable
        public T getValue() {
            int i10 = this.f90479d;
            if (i10 == 0) {
                return null;
            }
            return this.f90476a.get(i10 - 1);
        }

        public boolean isDone() {
            return this.f90478c;
        }

        public int size() {
            return this.f90479d;
        }
    }

    ReplayProcessor(a<T> aVar) {
        this.f90458b = aVar;
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> U8() {
        return new ReplayProcessor<>(new d(16));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> V8(int i10) {
        return new ReplayProcessor<>(new d(i10));
    }

    static <T> ReplayProcessor<T> W8() {
        return new ReplayProcessor<>(new c(Integer.MAX_VALUE));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> X8(int i10) {
        return new ReplayProcessor<>(new c(i10));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> Y8(long j10, TimeUnit timeUnit, h0 h0Var) {
        return new ReplayProcessor<>(new b(Integer.MAX_VALUE, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> Z8(long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
        return new ReplayProcessor<>(new b(i10, j10, timeUnit, h0Var));
    }

    @Nullable
    public Throwable N8() {
        a<T> aVar = this.f90458b;
        if (aVar.isDone()) {
            return aVar.g();
        }
        return null;
    }

    public boolean O8() {
        a<T> aVar = this.f90458b;
        return aVar.isDone() && aVar.g() == null;
    }

    public boolean P8() {
        return ((ReplaySubscription[]) this.f90460d.get()).length != 0;
    }

    public boolean Q8() {
        a<T> aVar = this.f90458b;
        return aVar.isDone() && aVar.g() != null;
    }

    /* access modifiers changed from: package-private */
    public boolean S8(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = (ReplaySubscription[]) this.f90460d.get();
            if (replaySubscriptionArr == f90457g) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replaySubscriptionArr2 = new ReplaySubscription[(length + 1)];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
        } while (!o.a(this.f90460d, replaySubscriptionArr, replaySubscriptionArr2));
        return true;
    }

    public void T8() {
        this.f90458b.a();
    }

    public T a9() {
        return this.f90458b.getValue();
    }

    public Object[] b9() {
        Object[] objArr = f90455e;
        Object[] c92 = c9(objArr);
        return c92 == objArr ? new Object[0] : c92;
    }

    public T[] c9(T[] tArr) {
        return this.f90458b.c(tArr);
    }

    public boolean d9() {
        return this.f90458b.size() != 0;
    }

    /* access modifiers changed from: package-private */
    public void e9(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = (ReplaySubscription[]) this.f90460d.get();
            if (replaySubscriptionArr != f90457g && replaySubscriptionArr != f90456f) {
                int length = replaySubscriptionArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (replaySubscriptionArr[i10] == replaySubscription) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        replaySubscriptionArr2 = f90456f;
                    } else {
                        ReplaySubscription[] replaySubscriptionArr3 = new ReplaySubscription[(length - 1)];
                        System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i10);
                        System.arraycopy(replaySubscriptionArr, i10 + 1, replaySubscriptionArr3, i10, (length - i10) - 1);
                        replaySubscriptionArr2 = replaySubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90460d, replaySubscriptionArr, replaySubscriptionArr2));
    }

    /* access modifiers changed from: package-private */
    public int f9() {
        return this.f90458b.size();
    }

    /* access modifiers changed from: package-private */
    public int g9() {
        return ((ReplaySubscription[]) this.f90460d.get()).length;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        ReplaySubscription replaySubscription = new ReplaySubscription(pVar, this);
        pVar.onSubscribe(replaySubscription);
        if (!S8(replaySubscription) || !replaySubscription.cancelled) {
            this.f90458b.d(replaySubscription);
        } else {
            e9(replaySubscription);
        }
    }

    public void onComplete() {
        if (!this.f90459c) {
            this.f90459c = true;
            a<T> aVar = this.f90458b;
            aVar.complete();
            for (ReplaySubscription d10 : (ReplaySubscription[]) this.f90460d.getAndSet(f90457g)) {
                aVar.d(d10);
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90459c) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90459c = true;
        a<T> aVar = this.f90458b;
        aVar.error(th2);
        for (ReplaySubscription d10 : (ReplaySubscription[]) this.f90460d.getAndSet(f90457g)) {
            aVar.d(d10);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f90459c) {
            a<T> aVar = this.f90458b;
            aVar.b(t10);
            for (ReplaySubscription d10 : (ReplaySubscription[]) this.f90460d.get()) {
                aVar.d(d10);
            }
        }
    }

    public void onSubscribe(q qVar) {
        if (this.f90459c) {
            qVar.cancel();
        } else {
            qVar.request(Long.MAX_VALUE);
        }
    }
}
