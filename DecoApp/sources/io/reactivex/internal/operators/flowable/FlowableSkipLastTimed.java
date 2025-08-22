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

public final class FlowableSkipLastTimed<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88470c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88471d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88472e;

    /* renamed from: f  reason: collision with root package name */
    final int f88473f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f88474g;

    static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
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

        SkipLastTimedSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
            this.downstream = pVar;
            this.time = j10;
            this.unit = timeUnit;
            this.scheduler = h0Var;
            this.queue = new a<>(i10);
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, p<? super T> pVar, boolean z12) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!z12) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.queue.clear();
                        pVar.onError(th2);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        pVar.onComplete();
                        return true;
                    }
                } else if (!z11) {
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
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                p<? super T> pVar = this.downstream;
                a<Object> aVar = this.queue;
                boolean z10 = this.delayError;
                TimeUnit timeUnit = this.unit;
                h0 h0Var = this.scheduler;
                long j10 = this.time;
                int i10 = 1;
                do {
                    long j11 = this.requested.get();
                    long j12 = 0;
                    while (j12 != j11) {
                        boolean z11 = this.done;
                        Long l10 = (Long) aVar.peek();
                        boolean z12 = l10 == null;
                        boolean z13 = (z12 || l10.longValue() <= h0Var.now(timeUnit) - j10) ? z12 : true;
                        if (!a(z11, z13, pVar, z10)) {
                            if (z13) {
                                break;
                            }
                            aVar.poll();
                            pVar.onNext(aVar.poll());
                            j12++;
                        } else {
                            return;
                        }
                    }
                    if (j12 != 0) {
                        b.e(this.requested, j12);
                    }
                    i10 = addAndGet(-i10);
                } while (i10 != 0);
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
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            this.queue.offer(Long.valueOf(this.scheduler.now(this.unit)), t10);
            b();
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

    public FlowableSkipLastTimed(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
        super(jVar);
        this.f88470c = j10;
        this.f88471d = timeUnit;
        this.f88472e = h0Var;
        this.f88473f = i10;
        this.f88474g = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new SkipLastTimedSubscriber(pVar, this.f88470c, this.f88471d, this.f88472e, this.f88473f, this.f88474g));
    }
}
