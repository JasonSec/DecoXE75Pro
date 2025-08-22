package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.j;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableConcatMap<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f88227c;

    /* renamed from: d  reason: collision with root package name */
    final int f88228d;

    /* renamed from: e  reason: collision with root package name */
    final ErrorMode f88229e;

    static abstract class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements io.reactivex.o<T>, b<R>, q {
        private static final long serialVersionUID = -3511336836796789179L;
        volatile boolean active;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapInner<R> inner = new ConcatMapInner<>(this);
        final int limit;
        final o<? super T, ? extends org.reactivestreams.o<? extends R>> mapper;
        final int prefetch;
        pl.o<T> queue;
        int sourceMode;
        q upstream;

        BaseConcatMapSubscriber(o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10) {
            this.mapper = oVar;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        public final void b() {
            this.active = false;
            d();
        }

        /* access modifiers changed from: package-private */
        public abstract void d();

        /* access modifiers changed from: package-private */
        public abstract void e();

        public final void onComplete() {
            this.done = true;
            d();
        }

        public final void onNext(T t10) {
            if (this.sourceMode == 2 || this.queue.offer(t10)) {
                d();
                return;
            }
            this.upstream.cancel();
            onError(new IllegalStateException("Queue full?!"));
        }

        public final void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        e();
                        d();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        e();
                        qVar.request((long) this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                e();
                qVar.request((long) this.prefetch);
            }
        }
    }

    static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R> {
        private static final long serialVersionUID = -2945777694260521066L;
        final p<? super R> downstream;
        final boolean veryEnd;

        ConcatMapDelayed(p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, boolean z10) {
            super(oVar, i10);
            this.downstream = pVar;
            this.veryEnd = z10;
        }

        public void a(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (!this.veryEnd) {
                    this.upstream.cancel();
                    this.done = true;
                }
                this.active = false;
                d();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void c(R r10) {
            this.downstream.onNext(r10);
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            Object obj;
            if (getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        boolean z10 = this.done;
                        if (!z10 || this.veryEnd || ((Throwable) this.errors.get()) == null) {
                            try {
                                T poll = this.queue.poll();
                                boolean z11 = poll == null;
                                if (z10 && z11) {
                                    Throwable terminate = this.errors.terminate();
                                    if (terminate != null) {
                                        this.downstream.onError(terminate);
                                        return;
                                    } else {
                                        this.downstream.onComplete();
                                        return;
                                    }
                                } else if (!z11) {
                                    org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.mapper.apply(poll), "The mapper returned a null Publisher");
                                    if (this.sourceMode != 1) {
                                        int i10 = this.consumed + 1;
                                        if (i10 == this.limit) {
                                            this.consumed = 0;
                                            this.upstream.request((long) i10);
                                        } else {
                                            this.consumed = i10;
                                        }
                                    }
                                    if (oVar instanceof Callable) {
                                        try {
                                            obj = ((Callable) oVar).call();
                                        } catch (Throwable th2) {
                                            io.reactivex.exceptions.a.b(th2);
                                            this.errors.addThrowable(th2);
                                            if (!this.veryEnd) {
                                                this.upstream.cancel();
                                            } else {
                                                obj = null;
                                            }
                                        }
                                        if (obj == null) {
                                            continue;
                                        } else if (this.inner.isUnbounded()) {
                                            this.downstream.onNext(obj);
                                        } else {
                                            this.active = true;
                                            this.inner.setSubscription(new SimpleScalarSubscription(obj, this.inner));
                                        }
                                    } else {
                                        this.active = true;
                                        oVar.subscribe(this.inner);
                                    }
                                }
                            } catch (Throwable th3) {
                                io.reactivex.exceptions.a.b(th3);
                                this.upstream.cancel();
                                this.errors.addThrowable(th3);
                            }
                        } else {
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.downstream.onSubscribe(this);
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                d();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void request(long j10) {
            this.inner.request(j10);
        }
    }

    static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R> {
        private static final long serialVersionUID = 7898995095634264146L;
        final p<? super R> downstream;
        final AtomicInteger wip = new AtomicInteger();

        ConcatMapImmediate(p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10) {
            super(oVar, i10);
            this.downstream = pVar;
        }

        public void a(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.downstream.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void c(R r10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(r10);
                if (!compareAndSet(1, 0)) {
                    this.downstream.onError(this.errors.terminate());
                }
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            if (this.wip.getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        boolean z10 = this.done;
                        try {
                            T poll = this.queue.poll();
                            boolean z11 = poll == null;
                            if (z10 && z11) {
                                this.downstream.onComplete();
                                return;
                            } else if (!z11) {
                                try {
                                    org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.mapper.apply(poll), "The mapper returned a null Publisher");
                                    if (this.sourceMode != 1) {
                                        int i10 = this.consumed + 1;
                                        if (i10 == this.limit) {
                                            this.consumed = 0;
                                            this.upstream.request((long) i10);
                                        } else {
                                            this.consumed = i10;
                                        }
                                    }
                                    if (oVar instanceof Callable) {
                                        try {
                                            Object call = ((Callable) oVar).call();
                                            if (call == null) {
                                                continue;
                                            } else if (!this.inner.isUnbounded()) {
                                                this.active = true;
                                                this.inner.setSubscription(new SimpleScalarSubscription(call, this.inner));
                                            } else if (get() == 0 && compareAndSet(0, 1)) {
                                                this.downstream.onNext(call);
                                                if (!compareAndSet(1, 0)) {
                                                    this.downstream.onError(this.errors.terminate());
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            io.reactivex.exceptions.a.b(th2);
                                            this.upstream.cancel();
                                            this.errors.addThrowable(th2);
                                            this.downstream.onError(this.errors.terminate());
                                            return;
                                        }
                                    } else {
                                        this.active = true;
                                        oVar.subscribe(this.inner);
                                    }
                                } catch (Throwable th3) {
                                    io.reactivex.exceptions.a.b(th3);
                                    this.upstream.cancel();
                                    this.errors.addThrowable(th3);
                                    this.downstream.onError(this.errors.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            io.reactivex.exceptions.a.b(th4);
                            this.upstream.cancel();
                            this.errors.addThrowable(th4);
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.downstream.onSubscribe(this);
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                this.inner.cancel();
                if (getAndIncrement() == 0) {
                    this.downstream.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void request(long j10) {
            this.inner.request(j10);
        }
    }

    static final class ConcatMapInner<R> extends SubscriptionArbiter implements io.reactivex.o<R> {
        private static final long serialVersionUID = 897683679971470653L;
        final b<R> parent;
        long produced;

        ConcatMapInner(b<R> bVar) {
            super(false);
            this.parent = bVar;
        }

        public void onComplete() {
            long j10 = this.produced;
            if (j10 != 0) {
                this.produced = 0;
                produced(j10);
            }
            this.parent.b();
        }

        public void onError(Throwable th2) {
            long j10 = this.produced;
            if (j10 != 0) {
                this.produced = 0;
                produced(j10);
            }
            this.parent.a(th2);
        }

        public void onNext(R r10) {
            this.produced++;
            this.parent.c(r10);
        }

        public void onSubscribe(q qVar) {
            setSubscription(qVar);
        }
    }

    static final class SimpleScalarSubscription<T> extends AtomicBoolean implements q {
        final p<? super T> downstream;
        final T value;

        SimpleScalarSubscription(T t10, p<? super T> pVar) {
            this.value = t10;
            this.downstream = pVar;
        }

        public void cancel() {
        }

        public void request(long j10) {
            if (j10 > 0 && compareAndSet(false, true)) {
                p<? super T> pVar = this.downstream;
                pVar.onNext(this.value);
                pVar.onComplete();
            }
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f88230a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.reactivex.internal.util.ErrorMode[] r0 = io.reactivex.internal.util.ErrorMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f88230a = r0
                io.reactivex.internal.util.ErrorMode r1 = io.reactivex.internal.util.ErrorMode.BOUNDARY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f88230a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.internal.util.ErrorMode r1 = io.reactivex.internal.util.ErrorMode.END     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableConcatMap.a.<clinit>():void");
        }
    }

    interface b<T> {
        void a(Throwable th2);

        void b();

        void c(T t10);
    }

    public FlowableConcatMap(j<T> jVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, ErrorMode errorMode) {
        super(jVar);
        this.f88227c = oVar;
        this.f88228d = i10;
        this.f88229e = errorMode;
    }

    public static <T, R> p<T> N8(p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, ErrorMode errorMode) {
        int i11 = a.f88230a[errorMode.ordinal()];
        return i11 != 1 ? i11 != 2 ? new ConcatMapImmediate(pVar, oVar, i10) : new ConcatMapDelayed(pVar, oVar, i10, true) : new ConcatMapDelayed(pVar, oVar, i10, false);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        if (!w0.b(this.f88548b, pVar, this.f88227c)) {
            this.f88548b.subscribe(N8(pVar, this.f88227c, this.f88228d, this.f88229e));
        }
    }
}
