package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import ol.c;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class FlowableScanSeed<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final c<R, ? super T, R> f88453c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<R> f88454d;

    static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = -1776795561228106469L;
        final c<R, ? super T, R> accumulator;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final p<? super R> downstream;
        Throwable error;
        final int limit;
        final int prefetch;
        final n<R> queue;
        final AtomicLong requested = new AtomicLong();
        q upstream;
        R value;

        ScanSeedSubscriber(p<? super R> pVar, c<R, ? super T, R> cVar, R r10, int i10) {
            this.downstream = pVar;
            this.accumulator = cVar;
            this.value = r10;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i10);
            this.queue = spscArrayQueue;
            spscArrayQueue.offer(r10);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10;
            Throwable th2;
            if (getAndIncrement() == 0) {
                p<? super R> pVar = this.downstream;
                n<R> nVar = this.queue;
                int i11 = this.limit;
                int i12 = this.consumed;
                int i13 = 1;
                do {
                    long j10 = this.requested.get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        } else if (this.cancelled) {
                            nVar.clear();
                            return;
                        } else {
                            boolean z10 = this.done;
                            if (!z10 || (th2 = this.error) == null) {
                                R poll = nVar.poll();
                                boolean z11 = poll == null;
                                if (z10 && z11) {
                                    pVar.onComplete();
                                    return;
                                } else if (z11) {
                                    break;
                                } else {
                                    pVar.onNext(poll);
                                    j11++;
                                    i12++;
                                    if (i12 == i11) {
                                        this.upstream.request((long) i11);
                                        i12 = 0;
                                    }
                                }
                            } else {
                                nVar.clear();
                                pVar.onError(th2);
                                return;
                            }
                        }
                    }
                    if (i10 == 0 && this.done) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            nVar.clear();
                            pVar.onError(th3);
                            return;
                        } else if (nVar.isEmpty()) {
                            pVar.onComplete();
                            return;
                        }
                    }
                    if (j11 != 0) {
                        b.e(this.requested, j11);
                    }
                    this.consumed = i12;
                    i13 = addAndGet(-i13);
                } while (i13 != 0);
            }
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                a();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            a();
        }

        public void onNext(T t10) {
            if (!this.done) {
                try {
                    R g10 = io.reactivex.internal.functions.a.g(this.accumulator.apply(this.value, t10), "The accumulator returned a null value");
                    this.value = g10;
                    this.queue.offer(g10);
                    a();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.upstream.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request((long) (this.prefetch - 1));
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                a();
            }
        }
    }

    public FlowableScanSeed(j<T> jVar, Callable<R> callable, c<R, ? super T, R> cVar) {
        super(jVar);
        this.f88453c = cVar;
        this.f88454d = callable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        try {
            this.f88548b.k6(new ScanSeedSubscriber(pVar, this.f88453c, io.reactivex.internal.functions.a.g(this.f88454d.call(), "The seed supplied is null"), j.Y()));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
