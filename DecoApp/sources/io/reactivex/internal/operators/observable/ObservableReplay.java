package io.reactivex.internal.operators.observable;

import androidx.camera.view.o;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableReplay<T> extends io.reactivex.observables.a<T> implements pl.g<T>, io.reactivex.internal.disposables.c {

    /* renamed from: e  reason: collision with root package name */
    static final a f89355e = new i();

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89356a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<ReplayObserver<T>> f89357b;

    /* renamed from: c  reason: collision with root package name */
    final a<T> f89358c;

    /* renamed from: d  reason: collision with root package name */
    final e0<T> f89359d;

    static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements e<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        int size;
        Node tail;

        BoundedReplayBuffer() {
            Node node = new Node((Object) null);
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
            a(new Node(e(NotificationLite.next(t10))));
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
            a(new Node(e(NotificationLite.complete())));
            o();
        }

        public final void d(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                int i10 = 1;
                do {
                    Node node = (Node) innerDisposable.a();
                    if (node == null) {
                        node = f();
                        innerDisposable.index = node;
                    }
                    while (!innerDisposable.isDisposed()) {
                        Node node2 = (Node) node.get();
                        if (node2 == null) {
                            innerDisposable.index = node;
                            i10 = innerDisposable.addAndGet(-i10);
                        } else if (NotificationLite.accept(i(node2.value), innerDisposable.child)) {
                            innerDisposable.index = null;
                            return;
                        } else {
                            node = node2;
                        }
                    }
                    innerDisposable.index = null;
                    return;
                } while (i10 != 0);
            }
        }

        /* access modifiers changed from: package-private */
        public Object e(Object obj) {
            return obj;
        }

        public final void error(Throwable th2) {
            a(new Node(e(NotificationLite.error(th2))));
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
            this.size--;
            l((Node) ((Node) get()).get());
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
                Node node2 = new Node((Object) null);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void n();

        /* access modifiers changed from: package-private */
        public void o() {
            m();
        }
    }

    static final class InnerDisposable<T> extends AtomicInteger implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 2728361546769921047L;
        volatile boolean cancelled;
        final g0<? super T> child;
        Object index;
        final ReplayObserver<T> parent;

        InnerDisposable(ReplayObserver<T> replayObserver, g0<? super T> g0Var) {
            this.parent = replayObserver;
            this.child = g0Var;
        }

        /* access modifiers changed from: package-private */
        public <U> U a() {
            return this.index;
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.parent.b(this);
                this.index = null;
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final Object value;

        Node(Object obj) {
            this.value = obj;
        }
    }

    static final class ReplayObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements g0<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        static final InnerDisposable[] f89360a = new InnerDisposable[0];

        /* renamed from: b  reason: collision with root package name */
        static final InnerDisposable[] f89361b = new InnerDisposable[0];
        private static final long serialVersionUID = -533785617179540163L;
        final e<T> buffer;
        boolean done;
        final AtomicReference<InnerDisposable[]> observers = new AtomicReference<>(f89360a);
        final AtomicBoolean shouldConnect = new AtomicBoolean();

        ReplayObserver(e<T> eVar) {
            this.buffer = eVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.observers.get();
                if (innerDisposableArr == f89361b) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[(length + 1)];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!o.a(this.observers, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* access modifiers changed from: package-private */
        public void b(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.observers.get();
                int length = innerDisposableArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (innerDisposableArr[i10].equals(innerDisposable)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerDisposableArr2 = f89360a;
                        } else {
                            InnerDisposable[] innerDisposableArr3 = new InnerDisposable[(length - 1)];
                            System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i10);
                            System.arraycopy(innerDisposableArr, i10 + 1, innerDisposableArr3, i10, (length - i10) - 1);
                            innerDisposableArr2 = innerDisposableArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!o.a(this.observers, innerDisposableArr, innerDisposableArr2));
        }

        /* access modifiers changed from: package-private */
        public void c() {
            for (InnerDisposable d10 : this.observers.get()) {
                this.buffer.d(d10);
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            for (InnerDisposable d10 : this.observers.getAndSet(f89361b)) {
                this.buffer.d(d10);
            }
        }

        public void dispose() {
            this.observers.set(f89361b);
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return this.observers.get() == f89361b;
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                d();
            }
        }

        public void onError(Throwable th2) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(th2);
                d();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                this.buffer.b(t10);
                c();
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                c();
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
                io.reactivex.internal.operators.observable.ObservableReplay$Node r2 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r2
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.observable.ObservableReplay$Node r3 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r3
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
                io.reactivex.internal.operators.observable.ObservableReplay$Node r3 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r3
                goto L_0x0018
            L_0x003c:
                if (r4 == 0) goto L_0x0041
                r10.l(r3)
            L_0x0041:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableReplay.SizeAndTimeBoundReplayBuffer.o():void");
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

    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements e<T> {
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

        public void d(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                g0<? super T> g0Var = innerDisposable.child;
                int i10 = 1;
                while (!innerDisposable.isDisposed()) {
                    int i11 = this.size;
                    Integer num = (Integer) innerDisposable.a();
                    int intValue = num != null ? num.intValue() : 0;
                    while (intValue < i11) {
                        if (!NotificationLite.accept(get(intValue), g0Var) && !innerDisposable.isDisposed()) {
                            intValue++;
                        } else {
                            return;
                        }
                    }
                    innerDisposable.index = Integer.valueOf(intValue);
                    i10 = innerDisposable.addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            }
        }

        public void error(Throwable th2) {
            add(NotificationLite.error(th2));
            this.size++;
        }
    }

    interface a<T> {
        e<T> call();
    }

    static final class b<R> implements ol.g<io.reactivex.disposables.b> {

        /* renamed from: a  reason: collision with root package name */
        private final ObserverResourceWrapper<R> f89362a;

        b(ObserverResourceWrapper<R> observerResourceWrapper) {
            this.f89362a = observerResourceWrapper;
        }

        /* renamed from: a */
        public void accept(io.reactivex.disposables.b bVar) {
            this.f89362a.setResource(bVar);
        }
    }

    static final class c<R, U> extends z<R> {

        /* renamed from: a  reason: collision with root package name */
        private final Callable<? extends io.reactivex.observables.a<U>> f89363a;

        /* renamed from: b  reason: collision with root package name */
        private final ol.o<? super z<U>, ? extends e0<R>> f89364b;

        c(Callable<? extends io.reactivex.observables.a<U>> callable, ol.o<? super z<U>, ? extends e0<R>> oVar) {
            this.f89363a = callable;
            this.f89364b = oVar;
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(g0<? super R> g0Var) {
            try {
                io.reactivex.observables.a aVar = (io.reactivex.observables.a) io.reactivex.internal.functions.a.g(this.f89363a.call(), "The connectableFactory returned a null ConnectableObservable");
                e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.f89364b.apply(aVar), "The selector returned a null ObservableSource");
                ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(g0Var);
                e0Var.subscribe(observerResourceWrapper);
                aVar.j(new b(observerResourceWrapper));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, (g0<?>) g0Var);
            }
        }
    }

    static final class d<T> extends io.reactivex.observables.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.observables.a<T> f89365a;

        /* renamed from: b  reason: collision with root package name */
        private final z<T> f89366b;

        d(io.reactivex.observables.a<T> aVar, z<T> zVar) {
            this.f89365a = aVar;
            this.f89366b = zVar;
        }

        public void j(ol.g<? super io.reactivex.disposables.b> gVar) {
            this.f89365a.j(gVar);
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(g0<? super T> g0Var) {
            this.f89366b.subscribe(g0Var);
        }
    }

    interface e<T> {
        void b(T t10);

        void complete();

        void d(InnerDisposable<T> innerDisposable);

        void error(Throwable th2);
    }

    static final class f<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f89367a;

        f(int i10) {
            this.f89367a = i10;
        }

        public e<T> call() {
            return new SizeBoundReplayBuffer(this.f89367a);
        }
    }

    static final class g<T> implements e0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicReference<ReplayObserver<T>> f89368a;

        /* renamed from: b  reason: collision with root package name */
        private final a<T> f89369b;

        g(AtomicReference<ReplayObserver<T>> atomicReference, a<T> aVar) {
            this.f89368a = atomicReference;
            this.f89369b = aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void subscribe(io.reactivex.g0<? super T> r4) {
            /*
                r3 = this;
            L_0x0000:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver<T>> r0 = r3.f89368a
                java.lang.Object r0 = r0.get()
                io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver r0 = (io.reactivex.internal.operators.observable.ObservableReplay.ReplayObserver) r0
                if (r0 != 0) goto L_0x0020
                io.reactivex.internal.operators.observable.ObservableReplay$a<T> r0 = r3.f89369b
                io.reactivex.internal.operators.observable.ObservableReplay$e r0 = r0.call()
                io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver r1 = new io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver
                r1.<init>(r0)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver<T>> r0 = r3.f89368a
                r2 = 0
                boolean r0 = androidx.camera.view.o.a(r0, r2, r1)
                if (r0 != 0) goto L_0x001f
                goto L_0x0000
            L_0x001f:
                r0 = r1
            L_0x0020:
                io.reactivex.internal.operators.observable.ObservableReplay$InnerDisposable r1 = new io.reactivex.internal.operators.observable.ObservableReplay$InnerDisposable
                r1.<init>(r0, r4)
                r4.onSubscribe(r1)
                r0.a(r1)
                boolean r4 = r1.isDisposed()
                if (r4 == 0) goto L_0x0035
                r0.b(r1)
                return
            L_0x0035:
                io.reactivex.internal.operators.observable.ObservableReplay$e<T> r4 = r0.buffer
                r4.d(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableReplay.g.subscribe(io.reactivex.g0):void");
        }
    }

    static final class h<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f89370a;

        /* renamed from: b  reason: collision with root package name */
        private final long f89371b;

        /* renamed from: c  reason: collision with root package name */
        private final TimeUnit f89372c;

        /* renamed from: d  reason: collision with root package name */
        private final h0 f89373d;

        h(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f89370a = i10;
            this.f89371b = j10;
            this.f89372c = timeUnit;
            this.f89373d = h0Var;
        }

        public e<T> call() {
            return new SizeAndTimeBoundReplayBuffer(this.f89370a, this.f89371b, this.f89372c, this.f89373d);
        }
    }

    static final class i implements a<Object> {
        i() {
        }

        public e<Object> call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    private ObservableReplay(e0<T> e0Var, e0<T> e0Var2, AtomicReference<ReplayObserver<T>> atomicReference, a<T> aVar) {
        this.f89359d = e0Var;
        this.f89356a = e0Var2;
        this.f89357b = atomicReference;
        this.f89358c = aVar;
    }

    public static <T> io.reactivex.observables.a<T> r(e0<T> e0Var, int i10) {
        return i10 == Integer.MAX_VALUE ? v(e0Var) : u(e0Var, new f(i10));
    }

    public static <T> io.reactivex.observables.a<T> s(e0<T> e0Var, long j10, TimeUnit timeUnit, h0 h0Var) {
        return t(e0Var, j10, timeUnit, h0Var, Integer.MAX_VALUE);
    }

    public static <T> io.reactivex.observables.a<T> t(e0<T> e0Var, long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
        return u(e0Var, new h(i10, j10, timeUnit, h0Var));
    }

    static <T> io.reactivex.observables.a<T> u(e0<T> e0Var, a<T> aVar) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.U(new ObservableReplay(new g(atomicReference, aVar), e0Var, atomicReference, aVar));
    }

    public static <T> io.reactivex.observables.a<T> v(e0<? extends T> e0Var) {
        return u(e0Var, f89355e);
    }

    public static <U, R> z<R> w(Callable<? extends io.reactivex.observables.a<U>> callable, ol.o<? super z<U>, ? extends e0<R>> oVar) {
        return io.reactivex.plugins.a.R(new c(callable, oVar));
    }

    public static <T> io.reactivex.observables.a<T> x(io.reactivex.observables.a<T> aVar, h0 h0Var) {
        return io.reactivex.plugins.a.U(new d(aVar, aVar.observeOn(h0Var)));
    }

    public void d(io.reactivex.disposables.b bVar) {
        o.a(this.f89357b, (ReplayObserver) bVar, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(ol.g<? super io.reactivex.disposables.b> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver<T>> r0 = r4.f89357b
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver r0 = (io.reactivex.internal.operators.observable.ObservableReplay.ReplayObserver) r0
            if (r0 == 0) goto L_0x0010
            boolean r1 = r0.isDisposed()
            if (r1 == 0) goto L_0x0025
        L_0x0010:
            io.reactivex.internal.operators.observable.ObservableReplay$a<T> r1 = r4.f89358c
            io.reactivex.internal.operators.observable.ObservableReplay$e r1 = r1.call()
            io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver r2 = new io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver
            r2.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservableReplay$ReplayObserver<T>> r1 = r4.f89357b
            boolean r0 = androidx.camera.view.o.a(r1, r0, r2)
            if (r0 != 0) goto L_0x0024
            goto L_0x0000
        L_0x0024:
            r0 = r2
        L_0x0025:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.shouldConnect
            boolean r1 = r1.get()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x0039
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.shouldConnect
            boolean r1 = r1.compareAndSet(r3, r2)
            if (r1 == 0) goto L_0x0039
            r1 = r2
            goto L_0x003a
        L_0x0039:
            r1 = r3
        L_0x003a:
            r5.accept(r0)     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x0044
            io.reactivex.e0<T> r5 = r4.f89356a
            r5.subscribe(r0)
        L_0x0044:
            return
        L_0x0045:
            r5 = move-exception
            if (r1 == 0) goto L_0x004d
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.shouldConnect
            r0.compareAndSet(r2, r3)
        L_0x004d:
            io.reactivex.exceptions.a.b(r5)
            java.lang.RuntimeException r5 = io.reactivex.internal.util.ExceptionHelper.f(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableReplay.j(ol.g):void");
    }

    public e0<T> source() {
        return this.f89356a;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89359d.subscribe(g0Var);
    }
}
