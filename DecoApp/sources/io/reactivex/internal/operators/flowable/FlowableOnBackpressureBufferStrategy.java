package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableOnBackpressureBufferStrategy<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88361c;

    /* renamed from: d  reason: collision with root package name */
    final ol.a f88362d;

    /* renamed from: e  reason: collision with root package name */
    final BackpressureOverflowStrategy f88363e;

    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = 3240706908776709697L;
        final long bufferSize;
        volatile boolean cancelled;
        final Deque<T> deque = new ArrayDeque();
        volatile boolean done;
        final p<? super T> downstream;
        Throwable error;
        final ol.a onOverflow;
        final AtomicLong requested = new AtomicLong();
        final BackpressureOverflowStrategy strategy;
        q upstream;

        OnBackpressureBufferStrategySubscriber(p<? super T> pVar, ol.a aVar, BackpressureOverflowStrategy backpressureOverflowStrategy, long j10) {
            this.downstream = pVar;
            this.onOverflow = aVar;
            this.strategy = backpressureOverflowStrategy;
            this.bufferSize = j10;
        }

        /* access modifiers changed from: package-private */
        public void a(Deque<T> deque2) {
            synchronized (deque2) {
                deque2.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int i10;
            boolean isEmpty;
            T poll;
            if (getAndIncrement() == 0) {
                Deque<T> deque2 = this.deque;
                p<? super T> pVar = this.downstream;
                int i11 = 1;
                do {
                    long j10 = this.requested.get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        } else if (this.cancelled) {
                            a(deque2);
                            return;
                        } else {
                            boolean z10 = this.done;
                            synchronized (deque2) {
                                poll = deque2.poll();
                            }
                            boolean z11 = poll == null;
                            if (z10) {
                                Throwable th2 = this.error;
                                if (th2 != null) {
                                    a(deque2);
                                    pVar.onError(th2);
                                    return;
                                } else if (z11) {
                                    pVar.onComplete();
                                    return;
                                }
                            }
                            if (z11) {
                                break;
                            }
                            pVar.onNext(poll);
                            j11++;
                        }
                    }
                    if (i10 == 0) {
                        if (this.cancelled) {
                            a(deque2);
                            return;
                        }
                        boolean z12 = this.done;
                        synchronized (deque2) {
                            isEmpty = deque2.isEmpty();
                        }
                        if (z12) {
                            Throwable th3 = this.error;
                            if (th3 != null) {
                                a(deque2);
                                pVar.onError(th3);
                                return;
                            } else if (isEmpty) {
                                pVar.onComplete();
                                return;
                            }
                        }
                    }
                    if (j11 != 0) {
                        b.e(this.requested, j11);
                    }
                    i11 = addAndGet(-i11);
                } while (i11 != 0);
            }
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                a(this.deque);
            }
        }

        public void onComplete() {
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            boolean z10;
            boolean z11;
            MissingBackpressureException th2;
            if (!this.done) {
                Deque<T> deque2 = this.deque;
                synchronized (deque2) {
                    z10 = false;
                    if (((long) deque2.size()) == this.bufferSize) {
                        int i10 = a.f88364a[this.strategy.ordinal()];
                        z11 = true;
                        if (i10 == 1) {
                            deque2.pollLast();
                        } else if (i10 == 2) {
                            deque2.poll();
                        }
                        deque2.offer(t10);
                        z11 = false;
                        z10 = true;
                    } else {
                        deque2.offer(t10);
                        z11 = false;
                    }
                }
                if (z10) {
                    ol.a aVar = this.onOverflow;
                    if (aVar != null) {
                        try {
                            aVar.run();
                        } catch (Throwable th3) {
                            th2 = th3;
                            io.reactivex.exceptions.a.b(th2);
                            this.upstream.cancel();
                        }
                    }
                } else if (z11) {
                    this.upstream.cancel();
                    th2 = new MissingBackpressureException();
                    onError(th2);
                } else {
                    b();
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                b();
            }
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f88364a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.reactivex.BackpressureOverflowStrategy[] r0 = io.reactivex.BackpressureOverflowStrategy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f88364a = r0
                io.reactivex.BackpressureOverflowStrategy r1 = io.reactivex.BackpressureOverflowStrategy.DROP_LATEST     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f88364a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.BackpressureOverflowStrategy r1 = io.reactivex.BackpressureOverflowStrategy.DROP_OLDEST     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy.a.<clinit>():void");
        }
    }

    public FlowableOnBackpressureBufferStrategy(j<T> jVar, long j10, ol.a aVar, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        super(jVar);
        this.f88361c = j10;
        this.f88362d = aVar;
        this.f88363e = backpressureOverflowStrategy;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new OnBackpressureBufferStrategySubscriber(pVar, this.f88362d, this.f88363e, this.f88361c));
    }
}
