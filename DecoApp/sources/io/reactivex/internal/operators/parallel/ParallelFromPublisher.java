package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.parallel.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class ParallelFromPublisher<T> extends a<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends T> f89889a;

    /* renamed from: b  reason: collision with root package name */
    final int f89890b;

    /* renamed from: c  reason: collision with root package name */
    final int f89891c;

    static final class ParallelDispatcher<T> extends AtomicInteger implements io.reactivex.o<T> {
        private static final long serialVersionUID = -4470634016609963609L;
        volatile boolean cancelled;
        volatile boolean done;
        final long[] emissions;
        Throwable error;
        int index;
        final int limit;
        final int prefetch;
        int produced;
        pl.o<T> queue;
        final AtomicLongArray requests;
        int sourceMode;
        final AtomicInteger subscriberCount = new AtomicInteger();
        final p<? super T>[] subscribers;
        q upstream;

        final class a implements q {

            /* renamed from: a  reason: collision with root package name */
            final int f89892a;

            /* renamed from: b  reason: collision with root package name */
            final int f89893b;

            a(int i10, int i11) {
                this.f89892a = i10;
                this.f89893b = i11;
            }

            public void cancel() {
                if (ParallelDispatcher.this.requests.compareAndSet(this.f89892a + this.f89893b, 0, 1)) {
                    ParallelDispatcher parallelDispatcher = ParallelDispatcher.this;
                    int i10 = this.f89893b;
                    parallelDispatcher.a(i10 + i10);
                }
            }

            public void request(long j10) {
                long j11;
                if (SubscriptionHelper.validate(j10)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.requests;
                    do {
                        j11 = atomicLongArray.get(this.f89892a);
                        if (j11 != Long.MAX_VALUE) {
                        } else {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f89892a, j11, b.c(j11, j10)));
                    if (ParallelDispatcher.this.subscriberCount.get() == this.f89893b) {
                        ParallelDispatcher.this.b();
                    }
                }
            }
        }

        ParallelDispatcher(p<? super T>[] pVarArr, int i10) {
            this.subscribers = pVarArr;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
            int length = pVarArr.length;
            int i11 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i11 + 1);
            this.requests = atomicLongArray;
            atomicLongArray.lazySet(i11, (long) length);
            this.emissions = new long[length];
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            if (this.requests.decrementAndGet(i10) == 0) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                if (this.sourceMode == 1) {
                    d();
                } else {
                    c();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            Throwable th2;
            pl.o<T> oVar = this.queue;
            p<? super T>[] pVarArr = this.subscribers;
            AtomicLongArray atomicLongArray = this.requests;
            long[] jArr = this.emissions;
            int length = jArr.length;
            int i10 = this.index;
            int i11 = this.produced;
            int i12 = 1;
            while (true) {
                int i13 = 0;
                int i14 = 0;
                while (!this.cancelled) {
                    boolean z10 = this.done;
                    if (!z10 || (th2 = this.error) == null) {
                        boolean isEmpty = oVar.isEmpty();
                        if (!z10 || !isEmpty) {
                            if (!isEmpty) {
                                long j10 = atomicLongArray.get(i10);
                                long j11 = jArr[i10];
                                if (j10 == j11 || atomicLongArray.get(length + i10) != 0) {
                                    i14++;
                                } else {
                                    try {
                                        T poll = oVar.poll();
                                        if (poll != null) {
                                            pVarArr[i10].onNext(poll);
                                            jArr[i10] = j11 + 1;
                                            i11++;
                                            if (i11 == this.limit) {
                                                this.upstream.request((long) i11);
                                                i11 = 0;
                                            }
                                            i14 = 0;
                                        }
                                    } catch (Throwable th3) {
                                        Throwable th4 = th3;
                                        io.reactivex.exceptions.a.b(th4);
                                        this.upstream.cancel();
                                        int length2 = pVarArr.length;
                                        while (i13 < length2) {
                                            pVarArr[i13].onError(th4);
                                            i13++;
                                        }
                                        return;
                                    }
                                }
                                i10++;
                                if (i10 == length) {
                                    i10 = 0;
                                    continue;
                                }
                                if (i14 == length) {
                                }
                            }
                            int i15 = get();
                            if (i15 == i12) {
                                this.index = i10;
                                this.produced = i11;
                                i12 = addAndGet(-i12);
                                if (i12 == 0) {
                                    return;
                                }
                            } else {
                                i12 = i15;
                            }
                        } else {
                            int length3 = pVarArr.length;
                            while (i13 < length3) {
                                pVarArr[i13].onComplete();
                                i13++;
                            }
                            return;
                        }
                    } else {
                        oVar.clear();
                        int length4 = pVarArr.length;
                        while (i13 < length4) {
                            pVarArr[i13].onError(th2);
                            i13++;
                        }
                        return;
                    }
                }
                oVar.clear();
                return;
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            pl.o<T> oVar = this.queue;
            p<? super T>[] pVarArr = this.subscribers;
            AtomicLongArray atomicLongArray = this.requests;
            long[] jArr = this.emissions;
            int length = jArr.length;
            int i10 = this.index;
            int i11 = 1;
            while (true) {
                int i12 = 0;
                int i13 = 0;
                while (!this.cancelled) {
                    if (oVar.isEmpty()) {
                        int length2 = pVarArr.length;
                        while (i12 < length2) {
                            pVarArr[i12].onComplete();
                            i12++;
                        }
                        return;
                    }
                    long j10 = atomicLongArray.get(i10);
                    long j11 = jArr[i10];
                    if (j10 == j11 || atomicLongArray.get(length + i10) != 0) {
                        i13++;
                    } else {
                        try {
                            T poll = oVar.poll();
                            if (poll == null) {
                                int length3 = pVarArr.length;
                                while (i12 < length3) {
                                    pVarArr[i12].onComplete();
                                    i12++;
                                }
                                return;
                            }
                            pVarArr[i10].onNext(poll);
                            jArr[i10] = j11 + 1;
                            i13 = 0;
                        } catch (Throwable th2) {
                            Throwable th3 = th2;
                            io.reactivex.exceptions.a.b(th3);
                            this.upstream.cancel();
                            int length4 = pVarArr.length;
                            while (i12 < length4) {
                                pVarArr[i12].onError(th3);
                                i12++;
                            }
                            return;
                        }
                    }
                    i10++;
                    if (i10 == length) {
                        i10 = 0;
                        continue;
                    }
                    if (i13 == length) {
                        int i14 = get();
                        if (i14 == i11) {
                            this.index = i10;
                            i11 = addAndGet(-i11);
                            if (i11 == 0) {
                                return;
                            }
                        } else {
                            i11 = i14;
                        }
                    }
                }
                oVar.clear();
                return;
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            p<? super T>[] pVarArr = this.subscribers;
            int length = pVarArr.length;
            int i10 = 0;
            while (i10 < length && !this.cancelled) {
                int i11 = i10 + 1;
                this.subscriberCount.lazySet(i11);
                pVarArr[i10].onSubscribe(new a(i10, length));
                i10 = i11;
            }
        }

        public void onComplete() {
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            if (this.sourceMode != 0 || this.queue.offer(t10)) {
                b();
                return;
            }
            this.upstream.cancel();
            onError(new MissingBackpressureException("Queue is full?"));
        }

        public void onSubscribe(q qVar) {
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
                        b();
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

    public ParallelFromPublisher(o<? extends T> oVar, int i10, int i11) {
        this.f89889a = oVar;
        this.f89890b = i10;
        this.f89891c = i11;
    }

    public int F() {
        return this.f89890b;
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            this.f89889a.subscribe(new ParallelDispatcher(pVarArr, this.f89891c));
        }
    }
}
