package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTakeLast<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final int f88485c;

    static final class TakeLastSubscriber<T> extends ArrayDeque<T> implements o<T>, q {
        private static final long serialVersionUID = 7240042530241604978L;
        volatile boolean cancelled;
        final int count;
        volatile boolean done;
        final p<? super T> downstream;
        final AtomicLong requested = new AtomicLong();
        q upstream;
        final AtomicInteger wip = new AtomicInteger();

        TakeLastSubscriber(p<? super T> pVar, int i10) {
            this.downstream = pVar;
            this.count = i10;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (this.wip.getAndIncrement() == 0) {
                p<? super T> pVar = this.downstream;
                long j10 = this.requested.get();
                while (!this.cancelled) {
                    if (this.done) {
                        long j11 = 0;
                        while (j11 != j10) {
                            if (!this.cancelled) {
                                Object poll = poll();
                                if (poll == null) {
                                    pVar.onComplete();
                                    return;
                                } else {
                                    pVar.onNext(poll);
                                    j11++;
                                }
                            } else {
                                return;
                            }
                        }
                        if (!(j11 == 0 || j10 == Long.MAX_VALUE)) {
                            j10 = this.requested.addAndGet(-j11);
                        }
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
        }

        public void onComplete() {
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (this.count == size()) {
                poll();
            }
            offer(t10);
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

    public FlowableTakeLast(j<T> jVar, int i10) {
        super(jVar);
        this.f88485c = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new TakeLastSubscriber(pVar, this.f88485c));
    }
}
