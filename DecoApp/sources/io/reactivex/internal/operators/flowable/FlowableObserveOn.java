package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableObserveOn<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final h0 f88354c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88355d;

    /* renamed from: e  reason: collision with root package name */
    final int f88356e;

    static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements o<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        pl.o<T> queue;
        final AtomicLong requested = new AtomicLong();
        int sourceMode;
        q upstream;
        final h0.c worker;

        BaseObserveOnSubscriber(h0.c cVar, boolean z10, int i10) {
            this.worker = cVar;
            this.delayError = z10;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
            if (r3 != null) goto L_0x0027;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean b(boolean r3, boolean r4, org.reactivestreams.p<?> r5) {
            /*
                r2 = this;
                boolean r0 = r2.cancelled
                r1 = 1
                if (r0 == 0) goto L_0x0009
                r2.clear()
                return r1
            L_0x0009:
                if (r3 == 0) goto L_0x0033
                boolean r3 = r2.delayError
                if (r3 == 0) goto L_0x001e
                if (r4 == 0) goto L_0x0033
                r2.cancelled = r1
                java.lang.Throwable r3 = r2.error
                if (r3 == 0) goto L_0x002f
                goto L_0x0027
            L_0x0018:
                io.reactivex.h0$c r3 = r2.worker
                r3.dispose()
                return r1
            L_0x001e:
                java.lang.Throwable r3 = r2.error
                if (r3 == 0) goto L_0x002b
                r2.cancelled = r1
                r2.clear()
            L_0x0027:
                r5.onError(r3)
                goto L_0x0018
            L_0x002b:
                if (r4 == 0) goto L_0x0033
                r2.cancelled = r1
            L_0x002f:
                r5.onComplete()
                goto L_0x0018
            L_0x0033:
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber.b(boolean, boolean, org.reactivestreams.p):boolean");
        }

        public final void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                this.worker.dispose();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public final void clear() {
            this.queue.clear();
        }

        /* access modifiers changed from: package-private */
        public abstract void d();

        /* access modifiers changed from: package-private */
        public abstract void e();

        /* access modifiers changed from: package-private */
        public abstract void f();

        /* access modifiers changed from: package-private */
        public final void g() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }

        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public final void onComplete() {
            if (!this.done) {
                this.done = true;
                g();
            }
        }

        public final void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            g();
        }

        public final void onNext(T t10) {
            if (!this.done) {
                if (this.sourceMode == 2) {
                    g();
                    return;
                }
                if (!this.queue.offer(t10)) {
                    this.upstream.cancel();
                    this.error = new MissingBackpressureException("Queue is full?!");
                    this.done = true;
                }
                g();
            }
        }

        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                g();
            }
        }

        public final int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        public final void run() {
            if (this.outputFused) {
                e();
            } else if (this.sourceMode == 1) {
                f();
            } else {
                d();
            }
        }
    }

    static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {
        private static final long serialVersionUID = 644624475404284533L;
        long consumed;
        final pl.a<? super T> downstream;

        ObserveOnConditionalSubscriber(pl.a<? super T> aVar, h0.c cVar, boolean z10, int i10) {
            super(cVar, z10, i10);
            this.downstream = aVar;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10;
            pl.a<? super T> aVar = this.downstream;
            pl.o<T> oVar = this.queue;
            long j10 = this.produced;
            long j11 = this.consumed;
            int i11 = 1;
            while (true) {
                long j12 = this.requested.get();
                while (true) {
                    i10 = (j10 > j12 ? 1 : (j10 == j12 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    }
                    boolean z10 = this.done;
                    try {
                        T poll = oVar.poll();
                        boolean z11 = poll == null;
                        if (!b(z10, z11, aVar)) {
                            if (z11) {
                                break;
                            }
                            if (aVar.p(poll)) {
                                j10++;
                            }
                            j11++;
                            if (j11 == ((long) this.limit)) {
                                this.upstream.request(j11);
                                j11 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        oVar.clear();
                        aVar.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (i10 != 0 || !b(this.done, oVar.isEmpty(), aVar)) {
                    int i12 = get();
                    if (i11 == i12) {
                        this.produced = j10;
                        this.consumed = j11;
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    } else {
                        i11 = i12;
                    }
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10 = 1;
            while (!this.cancelled) {
                boolean z10 = this.done;
                this.downstream.onNext(null);
                if (z10) {
                    this.cancelled = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
            if (r10.cancelled == false) goto L_0x0046;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0045, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004a, code lost:
            if (r1.isEmpty() == false) goto L_0x004d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004d, code lost:
            r6 = get();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0051, code lost:
            if (r5 != r6) goto L_0x005d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0053, code lost:
            r10.produced = r2;
            r5 = addAndGet(-r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005a, code lost:
            if (r5 != 0) goto L_0x0008;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x005c, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x005d, code lost:
            r5 = r6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void f() {
            /*
                r10 = this;
                pl.a<? super T> r0 = r10.downstream
                pl.o<T> r1 = r10.queue
                long r2 = r10.produced
                r4 = 1
                r5 = r4
            L_0x0008:
                java.util.concurrent.atomic.AtomicLong r6 = r10.requested
                long r6 = r6.get()
            L_0x000e:
                int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r8 == 0) goto L_0x0041
                java.lang.Object r8 = r1.poll()     // Catch:{ all -> 0x0032 }
                boolean r9 = r10.cancelled
                if (r9 == 0) goto L_0x001b
                return
            L_0x001b:
                if (r8 != 0) goto L_0x0028
            L_0x001d:
                r10.cancelled = r4
                r0.onComplete()
            L_0x0022:
                io.reactivex.h0$c r0 = r10.worker
                r0.dispose()
                return
            L_0x0028:
                boolean r8 = r0.p(r8)
                if (r8 == 0) goto L_0x000e
                r8 = 1
                long r2 = r2 + r8
                goto L_0x000e
            L_0x0032:
                r1 = move-exception
                io.reactivex.exceptions.a.b(r1)
                r10.cancelled = r4
                org.reactivestreams.q r2 = r10.upstream
                r2.cancel()
                r0.onError(r1)
                goto L_0x0022
            L_0x0041:
                boolean r6 = r10.cancelled
                if (r6 == 0) goto L_0x0046
                return
            L_0x0046:
                boolean r6 = r1.isEmpty()
                if (r6 == 0) goto L_0x004d
                goto L_0x001d
            L_0x004d:
                int r6 = r10.get()
                if (r5 != r6) goto L_0x005d
                r10.produced = r2
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L_0x0008
                return
            L_0x005d:
                r5 = r6
                goto L_0x0008
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableObserveOn.ObserveOnConditionalSubscriber.f():void");
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = lVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = lVar;
                        this.downstream.onSubscribe(this);
                        qVar.request((long) this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                qVar.request((long) this.prefetch);
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.queue.poll();
            if (!(poll == null || this.sourceMode == 1)) {
                long j10 = this.consumed + 1;
                if (j10 == ((long) this.limit)) {
                    this.consumed = 0;
                    this.upstream.request(j10);
                } else {
                    this.consumed = j10;
                }
            }
            return poll;
        }
    }

    static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements o<T> {
        private static final long serialVersionUID = -4547113800637756442L;
        final p<? super T> downstream;

        ObserveOnSubscriber(p<? super T> pVar, h0.c cVar, boolean z10, int i10) {
            super(cVar, z10, i10);
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10;
            p<? super T> pVar = this.downstream;
            pl.o<T> oVar = this.queue;
            long j10 = this.produced;
            int i11 = 1;
            while (true) {
                long j11 = this.requested.get();
                while (true) {
                    i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    }
                    boolean z10 = this.done;
                    try {
                        T poll = oVar.poll();
                        boolean z11 = poll == null;
                        if (!b(z10, z11, pVar)) {
                            if (z11) {
                                break;
                            }
                            pVar.onNext(poll);
                            j10++;
                            if (j10 == ((long) this.limit)) {
                                if (j11 != Long.MAX_VALUE) {
                                    j11 = this.requested.addAndGet(-j10);
                                }
                                this.upstream.request(j10);
                                j10 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.cancelled = true;
                        this.upstream.cancel();
                        oVar.clear();
                        pVar.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
                if (i10 != 0 || !b(this.done, oVar.isEmpty(), pVar)) {
                    int i12 = get();
                    if (i11 == i12) {
                        this.produced = j10;
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    } else {
                        i11 = i12;
                    }
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10 = 1;
            while (!this.cancelled) {
                boolean z10 = this.done;
                this.downstream.onNext(null);
                if (z10) {
                    this.cancelled = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0040, code lost:
            if (r10.cancelled == false) goto L_0x0043;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0042, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0047, code lost:
            if (r1.isEmpty() == false) goto L_0x004a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x004a, code lost:
            r6 = get();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004e, code lost:
            if (r5 != r6) goto L_0x005a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0050, code lost:
            r10.produced = r2;
            r5 = addAndGet(-r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0057, code lost:
            if (r5 != 0) goto L_0x0008;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0059, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005a, code lost:
            r5 = r6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void f() {
            /*
                r10 = this;
                org.reactivestreams.p<? super T> r0 = r10.downstream
                pl.o<T> r1 = r10.queue
                long r2 = r10.produced
                r4 = 1
                r5 = r4
            L_0x0008:
                java.util.concurrent.atomic.AtomicLong r6 = r10.requested
                long r6 = r6.get()
            L_0x000e:
                int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r8 == 0) goto L_0x003e
                java.lang.Object r8 = r1.poll()     // Catch:{ all -> 0x002f }
                boolean r9 = r10.cancelled
                if (r9 == 0) goto L_0x001b
                return
            L_0x001b:
                if (r8 != 0) goto L_0x0028
            L_0x001d:
                r10.cancelled = r4
                r0.onComplete()
            L_0x0022:
                io.reactivex.h0$c r0 = r10.worker
                r0.dispose()
                return
            L_0x0028:
                r0.onNext(r8)
                r8 = 1
                long r2 = r2 + r8
                goto L_0x000e
            L_0x002f:
                r1 = move-exception
                io.reactivex.exceptions.a.b(r1)
                r10.cancelled = r4
                org.reactivestreams.q r2 = r10.upstream
                r2.cancel()
                r0.onError(r1)
                goto L_0x0022
            L_0x003e:
                boolean r6 = r10.cancelled
                if (r6 == 0) goto L_0x0043
                return
            L_0x0043:
                boolean r6 = r1.isEmpty()
                if (r6 == 0) goto L_0x004a
                goto L_0x001d
            L_0x004a:
                int r6 = r10.get()
                if (r5 != r6) goto L_0x005a
                r10.produced = r2
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L_0x0008
                return
            L_0x005a:
                r5 = r6
                goto L_0x0008
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableObserveOn.ObserveOnSubscriber.f():void");
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = lVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = lVar;
                        this.downstream.onSubscribe(this);
                        qVar.request((long) this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                qVar.request((long) this.prefetch);
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.queue.poll();
            if (!(poll == null || this.sourceMode == 1)) {
                long j10 = this.produced + 1;
                if (j10 == ((long) this.limit)) {
                    this.produced = 0;
                    this.upstream.request(j10);
                } else {
                    this.produced = j10;
                }
            }
            return poll;
        }
    }

    public FlowableObserveOn(j<T> jVar, h0 h0Var, boolean z10, int i10) {
        super(jVar);
        this.f88354c = h0Var;
        this.f88355d = z10;
        this.f88356e = i10;
    }

    public void l6(p<? super T> pVar) {
        o oVar;
        j<T> jVar;
        h0.c createWorker = this.f88354c.createWorker();
        if (pVar instanceof pl.a) {
            jVar = this.f88548b;
            oVar = new ObserveOnConditionalSubscriber((pl.a) pVar, createWorker, this.f88355d, this.f88356e);
        } else {
            jVar = this.f88548b;
            oVar = new ObserveOnSubscriber(pVar, createWorker, this.f88355d, this.f88356e);
        }
        jVar.k6(oVar);
    }
}
