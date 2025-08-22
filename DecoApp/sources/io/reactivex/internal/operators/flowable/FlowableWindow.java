package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.n;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableWindow<T> extends a<T, j<T>> {

    /* renamed from: c  reason: collision with root package name */
    final long f88521c;

    /* renamed from: d  reason: collision with root package name */
    final long f88522d;

    /* renamed from: e  reason: collision with root package name */
    final int f88523e;

    static final class WindowExactSubscriber<T> extends AtomicInteger implements o<T>, q, Runnable {
        private static final long serialVersionUID = -2365647875069161133L;
        final int bufferSize;
        final p<? super j<T>> downstream;
        long index;
        final AtomicBoolean once = new AtomicBoolean();
        final long size;
        q upstream;
        UnicastProcessor<T> window;

        WindowExactSubscriber(p<? super j<T>> pVar, long j10, int i10) {
            super(1);
            this.downstream = pVar;
            this.size = j10;
            this.bufferSize = i10;
        }

        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        public void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onError(th2);
            }
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            long j10 = this.index;
            UnicastProcessor<T> unicastProcessor = this.window;
            if (j10 == 0) {
                getAndIncrement();
                unicastProcessor = UnicastProcessor.V8(this.bufferSize, this);
                this.window = unicastProcessor;
                this.downstream.onNext(unicastProcessor);
            }
            long j11 = j10 + 1;
            unicastProcessor.onNext(t10);
            if (j11 == this.size) {
                this.index = 0;
                this.window = null;
                unicastProcessor.onComplete();
                return;
            }
            this.index = j11;
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                this.upstream.request(b.d(this.size, j10));
            }
        }

        public void run() {
            if (decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    static final class WindowOverlapSubscriber<T> extends AtomicInteger implements o<T>, q, Runnable {
        private static final long serialVersionUID = 2428527070996323976L;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final p<? super j<T>> downstream;
        Throwable error;
        final AtomicBoolean firstRequest = new AtomicBoolean();
        long index;
        final AtomicBoolean once = new AtomicBoolean();
        long produced;
        final a<UnicastProcessor<T>> queue;
        final AtomicLong requested = new AtomicLong();
        final long size;
        final long skip;
        q upstream;
        final ArrayDeque<UnicastProcessor<T>> windows = new ArrayDeque<>();
        final AtomicInteger wip = new AtomicInteger();

        WindowOverlapSubscriber(p<? super j<T>> pVar, long j10, long j11, int i10) {
            super(1);
            this.downstream = pVar;
            this.size = j10;
            this.skip = j11;
            this.queue = new a<>(i10);
            this.bufferSize = i10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, p<?> pVar, a<?> aVar) {
            if (this.cancelled) {
                aVar.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    aVar.clear();
                    pVar.onError(th2);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    pVar.onComplete();
                    return true;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int i10;
            if (this.wip.getAndIncrement() == 0) {
                p<? super j<T>> pVar = this.downstream;
                a<UnicastProcessor<T>> aVar = this.queue;
                int i11 = 1;
                do {
                    long j10 = this.requested.get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        }
                        boolean z10 = this.done;
                        UnicastProcessor poll = aVar.poll();
                        boolean z11 = poll == null;
                        if (!a(z10, z11, pVar, aVar)) {
                            if (z11) {
                                break;
                            }
                            pVar.onNext(poll);
                            j11++;
                        } else {
                            return;
                        }
                    }
                    if (i10 != 0 || !a(this.done, aVar.isEmpty(), pVar, aVar)) {
                        if (!(j11 == 0 || j10 == Long.MAX_VALUE)) {
                            this.requested.addAndGet(-j11);
                        }
                        i11 = this.wip.addAndGet(-i11);
                    } else {
                        return;
                    }
                } while (i11 != 0);
            }
        }

        public void cancel() {
            this.cancelled = true;
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        public void onComplete() {
            if (!this.done) {
                Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
                while (it2.hasNext()) {
                    it2.next().onComplete();
                }
                this.windows.clear();
                this.done = true;
                b();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
            while (it2.hasNext()) {
                it2.next().onError(th2);
            }
            this.windows.clear();
            this.error = th2;
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            if (!this.done) {
                long j10 = this.index;
                if (j10 == 0 && !this.cancelled) {
                    getAndIncrement();
                    UnicastProcessor V8 = UnicastProcessor.V8(this.bufferSize, this);
                    this.windows.offer(V8);
                    this.queue.offer(V8);
                    b();
                }
                long j11 = j10 + 1;
                Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
                while (it2.hasNext()) {
                    it2.next().onNext(t10);
                }
                long j12 = this.produced + 1;
                if (j12 == this.size) {
                    this.produced = j12 - this.skip;
                    n poll = this.windows.poll();
                    if (poll != null) {
                        poll.onComplete();
                    }
                } else {
                    this.produced = j12;
                }
                if (j11 == this.skip) {
                    this.index = 0;
                } else {
                    this.index = j11;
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
            long j11;
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                    j11 = b.d(this.skip, j10);
                } else {
                    j11 = b.c(this.size, b.d(this.skip, j10 - 1));
                }
                this.upstream.request(j11);
                b();
            }
        }

        public void run() {
            if (decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    static final class WindowSkipSubscriber<T> extends AtomicInteger implements o<T>, q, Runnable {
        private static final long serialVersionUID = -8792836352386833856L;
        final int bufferSize;
        final p<? super j<T>> downstream;
        final AtomicBoolean firstRequest = new AtomicBoolean();
        long index;
        final AtomicBoolean once = new AtomicBoolean();
        final long size;
        final long skip;
        q upstream;
        UnicastProcessor<T> window;

        WindowSkipSubscriber(p<? super j<T>> pVar, long j10, long j11, int i10) {
            super(1);
            this.downstream = pVar;
            this.size = j10;
            this.skip = j11;
            this.bufferSize = i10;
        }

        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        public void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onError(th2);
            }
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            long j10 = this.index;
            UnicastProcessor<T> unicastProcessor = this.window;
            if (j10 == 0) {
                getAndIncrement();
                unicastProcessor = UnicastProcessor.V8(this.bufferSize, this);
                this.window = unicastProcessor;
                this.downstream.onNext(unicastProcessor);
            }
            long j11 = j10 + 1;
            if (unicastProcessor != null) {
                unicastProcessor.onNext(t10);
            }
            if (j11 == this.size) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            if (j11 == this.skip) {
                this.index = 0;
            } else {
                this.index = j11;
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
                this.upstream.request((this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) ? b.d(this.skip, j10) : b.c(b.d(this.size, j10), b.d(this.skip - this.size, j10 - 1)));
            }
        }

        public void run() {
            if (decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    public FlowableWindow(j<T> jVar, long j10, long j11, int i10) {
        super(jVar);
        this.f88521c = j10;
        this.f88522d = j11;
        this.f88523e = i10;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [io.reactivex.o] */
    /* JADX WARNING: type inference failed for: r1v3, types: [io.reactivex.internal.operators.flowable.FlowableWindow$WindowOverlapSubscriber] */
    /* JADX WARNING: type inference failed for: r1v4, types: [io.reactivex.internal.operators.flowable.FlowableWindow$WindowSkipSubscriber] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super io.reactivex.j<T>> r10) {
        /*
            r9 = this;
            long r0 = r9.f88522d
            long r2 = r9.f88521c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x0017
            io.reactivex.j<T> r0 = r9.f88548b
            io.reactivex.internal.operators.flowable.FlowableWindow$WindowExactSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableWindow$WindowExactSubscriber
            long r2 = r9.f88521c
            int r4 = r9.f88523e
            r1.<init>(r10, r2, r4)
            r0.k6(r1)
            goto L_0x003d
        L_0x0017:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x002b
            io.reactivex.j<T> r0 = r9.f88548b
            io.reactivex.internal.operators.flowable.FlowableWindow$WindowSkipSubscriber r8 = new io.reactivex.internal.operators.flowable.FlowableWindow$WindowSkipSubscriber
            long r3 = r9.f88521c
            long r5 = r9.f88522d
            int r7 = r9.f88523e
            r1 = r8
            r2 = r10
            r1.<init>(r2, r3, r5, r7)
            goto L_0x003a
        L_0x002b:
            io.reactivex.j<T> r0 = r9.f88548b
            io.reactivex.internal.operators.flowable.FlowableWindow$WindowOverlapSubscriber r8 = new io.reactivex.internal.operators.flowable.FlowableWindow$WindowOverlapSubscriber
            long r3 = r9.f88521c
            long r5 = r9.f88522d
            int r7 = r9.f88523e
            r1 = r8
            r2 = r10
            r1.<init>(r2, r3, r5, r7)
        L_0x003a:
            r0.k6(r8)
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableWindow.l6(org.reactivestreams.p):void");
    }
}
