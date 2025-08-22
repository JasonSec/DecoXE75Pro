package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTakeLastTimed<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88486c;

    /* renamed from: d  reason: collision with root package name */
    final long f88487d;

    /* renamed from: e  reason: collision with root package name */
    final TimeUnit f88488e;

    /* renamed from: f  reason: collision with root package name */
    final h0 f88489f;

    /* renamed from: g  reason: collision with root package name */
    final int f88490g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f88491h;

    static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final long count;
        final boolean delayError;
        volatile boolean done;
        final p<? super T> downstream;
        Throwable error;
        final a<Object> queue;
        final AtomicLong requested = new AtomicLong();
        final h0 scheduler;
        final long time;
        final TimeUnit unit;
        q upstream;

        TakeLastTimedSubscriber(p<? super T> pVar, long j10, long j11, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
            this.downstream = pVar;
            this.count = j10;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = h0Var;
            this.queue = new a<>(i10);
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, p<? super T> pVar, boolean z11) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z11) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    pVar.onError(th2);
                    return true;
                } else if (!z10) {
                    return false;
                } else {
                    pVar.onComplete();
                    return true;
                }
            } else if (!z10) {
                return false;
            } else {
                Throwable th3 = this.error;
                if (th3 != null) {
                    pVar.onError(th3);
                } else {
                    pVar.onComplete();
                }
                return true;
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                p<? super T> pVar = this.downstream;
                a<Object> aVar = this.queue;
                boolean z10 = this.delayError;
                int i10 = 1;
                do {
                    if (this.done) {
                        if (!a(aVar.isEmpty(), pVar, z10)) {
                            long j10 = this.requested.get();
                            long j11 = 0;
                            while (true) {
                                if (!a(aVar.peek() == null, pVar, z10)) {
                                    if (j10 != j11) {
                                        aVar.poll();
                                        pVar.onNext(aVar.poll());
                                        j11++;
                                    } else if (j11 != 0) {
                                        b.e(this.requested, j11);
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    i10 = addAndGet(-i10);
                } while (i10 != 0);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(long j10, a<Object> aVar) {
            long j11 = this.time;
            long j12 = this.count;
            boolean z10 = j12 == Long.MAX_VALUE;
            while (!aVar.isEmpty()) {
                if (((Long) aVar.peek()).longValue() < j10 - j11 || (!z10 && ((long) (aVar.p() >> 1)) > j12)) {
                    aVar.poll();
                    aVar.poll();
                } else {
                    return;
                }
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void onComplete() {
            c(this.scheduler.now(this.unit), this.queue);
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            if (this.delayError) {
                c(this.scheduler.now(this.unit), this.queue);
            }
            this.error = th2;
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            a<Object> aVar = this.queue;
            long now = this.scheduler.now(this.unit);
            aVar.offer(Long.valueOf(now), t10);
            c(now, aVar);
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

    public FlowableTakeLastTimed(j<T> jVar, long j10, long j11, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
        super(jVar);
        this.f88486c = j10;
        this.f88487d = j11;
        this.f88488e = timeUnit;
        this.f88489f = h0Var;
        this.f88490g = i10;
        this.f88491h = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new TakeLastTimedSubscriber(pVar, this.f88486c, this.f88487d, this.f88488e, this.f88489f, this.f88490g, this.f88491h));
    }
}
