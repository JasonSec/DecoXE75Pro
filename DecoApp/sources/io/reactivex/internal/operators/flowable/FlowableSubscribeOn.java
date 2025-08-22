package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableSubscribeOn<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final h0 f88476c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88477d;

    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements o<T>, q, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final p<? super T> downstream;
        final boolean nonScheduledRequests;
        final AtomicLong requested = new AtomicLong();
        org.reactivestreams.o<T> source;
        final AtomicReference<q> upstream = new AtomicReference<>();
        final h0.c worker;

        static final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final q f88478a;

            /* renamed from: b  reason: collision with root package name */
            final long f88479b;

            a(q qVar, long j10) {
                this.f88478a = qVar;
                this.f88479b = j10;
            }

            public void run() {
                this.f88478a.request(this.f88479b);
            }
        }

        SubscribeOnSubscriber(p<? super T> pVar, h0.c cVar, org.reactivestreams.o<T> oVar, boolean z10) {
            this.downstream = pVar;
            this.worker = cVar;
            this.source = oVar;
            this.nonScheduledRequests = !z10;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10, q qVar) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                qVar.request(j10);
            } else {
                this.worker.schedule(new a(qVar, j10));
            }
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this.upstream, qVar)) {
                long andSet = this.requested.getAndSet(0);
                if (andSet != 0) {
                    a(andSet, qVar);
                }
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                q qVar = this.upstream.get();
                if (qVar != null) {
                    a(j10, qVar);
                    return;
                }
                b.a(this.requested, j10);
                q qVar2 = this.upstream.get();
                if (qVar2 != null) {
                    long andSet = this.requested.getAndSet(0);
                    if (andSet != 0) {
                        a(andSet, qVar2);
                    }
                }
            }
        }

        public void run() {
            lazySet(Thread.currentThread());
            org.reactivestreams.o<T> oVar = this.source;
            this.source = null;
            oVar.subscribe(this);
        }
    }

    public FlowableSubscribeOn(j<T> jVar, h0 h0Var, boolean z10) {
        super(jVar);
        this.f88476c = h0Var;
        this.f88477d = z10;
    }

    public void l6(p<? super T> pVar) {
        h0.c createWorker = this.f88476c.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(pVar, createWorker, this.f88548b, this.f88477d);
        pVar.onSubscribe(subscribeOnSubscriber);
        createWorker.schedule(subscribeOnSubscriber);
    }
}
