package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.j;
import io.reactivex.plugins.a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;
import pl.n;

public final class FlowableFlatMap<T, U> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends U>> f88256c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88257d;

    /* renamed from: e  reason: collision with root package name */
    final int f88258e;

    /* renamed from: f  reason: collision with root package name */
    final int f88259f;

    static final class InnerSubscriber<T, U> extends AtomicReference<q> implements io.reactivex.o<U>, b {
        private static final long serialVersionUID = -4606175640614850599L;
        final int bufferSize;
        volatile boolean done;
        int fusionMode;

        /* renamed from: id  reason: collision with root package name */
        final long f88260id;
        final int limit;
        final MergeSubscriber<T, U> parent;
        long produced;
        volatile pl.o<U> queue;

        InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j10) {
            this.f88260id = j10;
            this.parent = mergeSubscriber;
            int i10 = mergeSubscriber.bufferSize;
            this.bufferSize = i10;
            this.limit = i10 >> 2;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10) {
            if (this.fusionMode != 1) {
                long j11 = this.produced + j10;
                if (j11 >= ((long) this.limit)) {
                    this.produced = 0;
                    ((q) get()).request(j11);
                    return;
                }
                this.produced = j11;
            }
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.done = true;
            this.parent.e();
        }

        public void onError(Throwable th2) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.i(this, th2);
        }

        public void onNext(U u10) {
            if (this.fusionMode != 2) {
                this.parent.k(u10, this);
            } else {
                this.parent.e();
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
                        this.parent.e();
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = lVar;
                    }
                }
                qVar.request((long) this.bufferSize);
            }
        }
    }

    static final class MergeSubscriber<T, U> extends AtomicInteger implements io.reactivex.o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        static final InnerSubscriber<?, ?>[] f88261a = new InnerSubscriber[0];

        /* renamed from: b  reason: collision with root package name */
        static final InnerSubscriber<?, ?>[] f88262b = new InnerSubscriber[0];
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final p<? super U> downstream;
        final AtomicThrowable errs = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final o<? super T, ? extends org.reactivestreams.o<? extends U>> mapper;
        final int maxConcurrency;
        volatile n<U> queue;
        final AtomicLong requested;
        int scalarEmitted;
        final int scalarLimit;
        final AtomicReference<InnerSubscriber<?, ?>[]> subscribers;
        long uniqueId;
        q upstream;

        MergeSubscriber(p<? super U> pVar, o<? super T, ? extends org.reactivestreams.o<? extends U>> oVar, boolean z10, int i10, int i11) {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
            this.subscribers = atomicReference;
            this.requested = new AtomicLong();
            this.downstream = pVar;
            this.mapper = oVar;
            this.delayErrors = z10;
            this.maxConcurrency = i10;
            this.bufferSize = i11;
            this.scalarLimit = Math.max(1, i10 >> 1);
            atomicReference.lazySet(f88261a);
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                if (innerSubscriberArr == f88262b) {
                    innerSubscriber.dispose();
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
        public boolean b() {
            if (this.cancelled) {
                c();
                return true;
            } else if (this.delayErrors || this.errs.get() == null) {
                return false;
            } else {
                c();
                Throwable terminate = this.errs.terminate();
                if (terminate != ExceptionHelper.f90335a) {
                    this.downstream.onError(terminate);
                }
                return true;
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            n<U> nVar = this.queue;
            if (nVar != null) {
                nVar.clear();
            }
        }

        public void cancel() {
            n<U> nVar;
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                d();
                if (getAndIncrement() == 0 && (nVar = this.queue) != null) {
                    nVar.clear();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2 = (InnerSubscriber[]) this.subscribers.get();
            InnerSubscriber<?, ?>[] innerSubscriberArr3 = f88262b;
            if (innerSubscriberArr2 != innerSubscriberArr3 && (innerSubscriberArr = (InnerSubscriber[]) this.subscribers.getAndSet(innerSubscriberArr3)) != innerSubscriberArr3) {
                for (InnerSubscriber<?, ?> dispose : innerSubscriberArr) {
                    dispose.dispose();
                }
                Throwable terminate = this.errs.terminate();
                if (terminate != null && terminate != ExceptionHelper.f90335a) {
                    a.Y(terminate);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                f();
            }
        }

        /* access modifiers changed from: package-private */
        public void f() {
            long j10;
            boolean z10;
            long j11;
            long j12;
            int i10;
            long j13;
            p<? super U> pVar = this.downstream;
            int i11 = 1;
            while (!b()) {
                n<U> nVar = this.queue;
                long j14 = this.requested.get();
                boolean z11 = j14 == Long.MAX_VALUE;
                long j15 = 0;
                long j16 = 0;
                if (nVar != null) {
                    while (true) {
                        long j17 = 0;
                        U u10 = null;
                        while (true) {
                            if (j14 == 0) {
                                break;
                            }
                            U poll = nVar.poll();
                            if (!b()) {
                                if (poll == null) {
                                    u10 = poll;
                                    break;
                                }
                                pVar.onNext(poll);
                                j16++;
                                j17++;
                                j14--;
                                u10 = poll;
                            } else {
                                return;
                            }
                        }
                        if (j17 != 0) {
                            j14 = z11 ? Long.MAX_VALUE : this.requested.addAndGet(-j17);
                        }
                        if (j14 == 0 || u10 == null) {
                            break;
                        }
                    }
                }
                boolean z12 = this.done;
                n<U> nVar2 = this.queue;
                InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (!z12 || ((nVar2 != null && !nVar2.isEmpty()) || length != 0)) {
                    int i12 = i11;
                    if (length != 0) {
                        long j18 = this.lastId;
                        int i13 = this.lastIndex;
                        if (length <= i13 || innerSubscriberArr[i13].f88260id != j18) {
                            if (length <= i13) {
                                i13 = 0;
                            }
                            for (int i14 = 0; i14 < length && innerSubscriberArr[i13].f88260id != j18; i14++) {
                                i13++;
                                if (i13 == length) {
                                    i13 = 0;
                                }
                            }
                            this.lastIndex = i13;
                            this.lastId = innerSubscriberArr[i13].f88260id;
                        }
                        int i15 = i13;
                        boolean z13 = false;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                z10 = z13;
                                break;
                            } else if (!b()) {
                                InnerSubscriber innerSubscriber = innerSubscriberArr[i15];
                                U u11 = null;
                                while (!b()) {
                                    pl.o<U> oVar = innerSubscriber.queue;
                                    int i17 = length;
                                    if (oVar != null) {
                                        U u12 = u11;
                                        long j19 = j15;
                                        while (true) {
                                            if (j10 == j15) {
                                                break;
                                            }
                                            try {
                                                U poll2 = oVar.poll();
                                                if (poll2 == null) {
                                                    u12 = poll2;
                                                    j15 = 0;
                                                    break;
                                                }
                                                pVar.onNext(poll2);
                                                if (!b()) {
                                                    j10--;
                                                    j19++;
                                                    u12 = poll2;
                                                    j15 = 0;
                                                } else {
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                Throwable th3 = th2;
                                                io.reactivex.exceptions.a.b(th3);
                                                innerSubscriber.dispose();
                                                this.errs.addThrowable(th3);
                                                if (!this.delayErrors) {
                                                    this.upstream.cancel();
                                                }
                                                if (!b()) {
                                                    j(innerSubscriber);
                                                    i16++;
                                                    z13 = true;
                                                    i10 = 1;
                                                } else {
                                                    return;
                                                }
                                            }
                                        }
                                        if (j19 != j15) {
                                            j10 = !z11 ? this.requested.addAndGet(-j19) : Long.MAX_VALUE;
                                            innerSubscriber.a(j19);
                                            j13 = 0;
                                        } else {
                                            j13 = j15;
                                        }
                                        if (!(j10 == j13 || u12 == null)) {
                                            length = i17;
                                            u11 = u12;
                                            j15 = 0;
                                        }
                                    }
                                    boolean z14 = innerSubscriber.done;
                                    pl.o<U> oVar2 = innerSubscriber.queue;
                                    if (z14 && (oVar2 == null || oVar2.isEmpty())) {
                                        j(innerSubscriber);
                                        if (!b()) {
                                            j16++;
                                            z13 = true;
                                        } else {
                                            return;
                                        }
                                    }
                                    if (j10 == 0) {
                                        z10 = z13;
                                        break;
                                    }
                                    i15++;
                                    if (i15 == i17) {
                                        i15 = 0;
                                    }
                                    i10 = 1;
                                    i16 += i10;
                                    length = i17;
                                    j15 = 0;
                                }
                                return;
                            } else {
                                return;
                            }
                        }
                        this.lastIndex = i15;
                        this.lastId = innerSubscriberArr[i15].f88260id;
                        j12 = j16;
                        j11 = 0;
                    } else {
                        j11 = 0;
                        j12 = j16;
                        z10 = false;
                    }
                    if (j12 != j11 && !this.cancelled) {
                        this.upstream.request(j12);
                    }
                    if (z10) {
                        i11 = i12;
                    } else {
                        i11 = addAndGet(-i12);
                        if (i11 == 0) {
                            return;
                        }
                    }
                } else {
                    Throwable terminate = this.errs.terminate();
                    if (terminate == ExceptionHelper.f90335a) {
                        return;
                    }
                    if (terminate == null) {
                        pVar.onComplete();
                        return;
                    } else {
                        pVar.onError(terminate);
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public pl.o<U> g(InnerSubscriber<T, U> innerSubscriber) {
            pl.o<U> oVar = innerSubscriber.queue;
            if (oVar != null) {
                return oVar;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.bufferSize);
            innerSubscriber.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        /* access modifiers changed from: package-private */
        public pl.o<U> h() {
            n<U> nVar = this.queue;
            if (nVar == null) {
                nVar = this.maxConcurrency == Integer.MAX_VALUE ? new io.reactivex.internal.queue.a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                this.queue = nVar;
            }
            return nVar;
        }

        /* access modifiers changed from: package-private */
        public void i(InnerSubscriber<T, U> innerSubscriber, Throwable th2) {
            if (this.errs.addThrowable(th2)) {
                innerSubscriber.done = true;
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    for (InnerSubscriber dispose : (InnerSubscriber[]) this.subscribers.getAndSet(f88262b)) {
                        dispose.dispose();
                    }
                }
                e();
                return;
            }
            a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void j(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<T, U>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (innerSubscriberArr[i10] == innerSubscriber) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerSubscriberArr2 = f88261a;
                        } else {
                            InnerSubscriber<?, ?>[] innerSubscriberArr3 = new InnerSubscriber[(length - 1)];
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

        /* access modifiers changed from: package-private */
        public void k(U u10, InnerSubscriber<T, U> innerSubscriber) {
            MissingBackpressureException missingBackpressureException;
            if (get() != 0 || !compareAndSet(0, 1)) {
                pl.o oVar = innerSubscriber.queue;
                if (oVar == null) {
                    oVar = new SpscArrayQueue(this.bufferSize);
                    innerSubscriber.queue = oVar;
                }
                if (!oVar.offer(u10)) {
                    missingBackpressureException = new MissingBackpressureException("Inner queue full?!");
                } else {
                    if (getAndIncrement() != 0) {
                        return;
                    }
                    f();
                    return;
                }
            } else {
                long j10 = this.requested.get();
                pl.o<U> oVar2 = innerSubscriber.queue;
                if (j10 == 0 || (oVar2 != null && !oVar2.isEmpty())) {
                    if (oVar2 == null) {
                        oVar2 = g(innerSubscriber);
                    }
                    if (!oVar2.offer(u10)) {
                        missingBackpressureException = new MissingBackpressureException("Inner queue full?!");
                    }
                } else {
                    this.downstream.onNext(u10);
                    if (j10 != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    innerSubscriber.a(1);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
                f();
                return;
            }
            onError(missingBackpressureException);
        }

        /* access modifiers changed from: package-private */
        public void l(U u10) {
            IllegalStateException illegalStateException;
            if (get() == 0 && compareAndSet(0, 1)) {
                long j10 = this.requested.get();
                pl.o oVar = this.queue;
                if (j10 == 0 || (oVar != null && !oVar.isEmpty())) {
                    if (oVar == null) {
                        oVar = h();
                    }
                    if (!oVar.offer(u10)) {
                        illegalStateException = new IllegalStateException("Scalar queue full?!");
                    }
                } else {
                    this.downstream.onNext(u10);
                    if (j10 != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                        int i10 = this.scalarEmitted + 1;
                        this.scalarEmitted = i10;
                        int i11 = this.scalarLimit;
                        if (i10 == i11) {
                            this.scalarEmitted = 0;
                            this.upstream.request((long) i11);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
                f();
                return;
            } else if (!h().offer(u10)) {
                illegalStateException = new IllegalStateException("Scalar queue full?!");
            } else {
                if (getAndIncrement() != 0) {
                    return;
                }
                f();
                return;
            }
            onError(illegalStateException);
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                e();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
            } else if (this.errs.addThrowable(th2)) {
                this.done = true;
                if (!this.delayErrors) {
                    for (InnerSubscriber dispose : (InnerSubscriber[]) this.subscribers.getAndSet(f88262b)) {
                        dispose.dispose();
                    }
                }
                e();
            } else {
                a.Y(th2);
            }
        }

        public void onNext(T t10) {
            if (!this.done) {
                try {
                    org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null Publisher");
                    if (oVar instanceof Callable) {
                        try {
                            Object call = ((Callable) oVar).call();
                            if (call != null) {
                                l(call);
                            } else if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                                int i10 = this.scalarEmitted + 1;
                                this.scalarEmitted = i10;
                                int i11 = this.scalarLimit;
                                if (i10 == i11) {
                                    this.scalarEmitted = 0;
                                    this.upstream.request((long) i11);
                                }
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            this.errs.addThrowable(th2);
                            e();
                        }
                    } else {
                        long j10 = this.uniqueId;
                        this.uniqueId = 1 + j10;
                        InnerSubscriber innerSubscriber = new InnerSubscriber(this, j10);
                        if (a(innerSubscriber)) {
                            oVar.subscribe(innerSubscriber);
                        }
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    this.upstream.cancel();
                    onError(th3);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                if (!this.cancelled) {
                    int i10 = this.maxConcurrency;
                    qVar.request(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i10);
                }
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this.requested, j10);
                e();
            }
        }
    }

    public FlowableFlatMap(j<T> jVar, o<? super T, ? extends org.reactivestreams.o<? extends U>> oVar, boolean z10, int i10, int i11) {
        super(jVar);
        this.f88256c = oVar;
        this.f88257d = z10;
        this.f88258e = i10;
        this.f88259f = i11;
    }

    public static <T, U> io.reactivex.o<T> N8(p<? super U> pVar, o<? super T, ? extends org.reactivestreams.o<? extends U>> oVar, boolean z10, int i10, int i11) {
        return new MergeSubscriber(pVar, oVar, z10, i10, i11);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        if (!w0.b(this.f88548b, pVar, this.f88256c)) {
            this.f88548b.k6(N8(pVar, this.f88256c, this.f88257d, this.f88258e, this.f88259f));
        }
    }
}
