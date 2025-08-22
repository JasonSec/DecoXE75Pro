package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.subscribers.e;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableSamplePublisher<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88445b;

    /* renamed from: c  reason: collision with root package name */
    final o<?> f88446c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88447d;

    static final class SampleMainEmitLast<T> extends SamplePublisherSubscriber<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        volatile boolean done;
        final AtomicInteger wip = new AtomicInteger();

        SampleMainEmitLast(p<? super T> pVar, o<?> oVar) {
            super(pVar, oVar);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                c();
                this.downstream.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    boolean z10 = this.done;
                    c();
                    if (z10) {
                        this.downstream.onComplete();
                        return;
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }
    }

    static final class SampleMainNoLast<T> extends SamplePublisherSubscriber<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        SampleMainNoLast(p<? super T> pVar, o<?> oVar) {
            super(pVar, oVar);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.downstream.onComplete();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            c();
        }
    }

    static abstract class SamplePublisherSubscriber<T> extends AtomicReference<T> implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = -3517602651313910099L;
        final p<? super T> downstream;
        final AtomicReference<q> other = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final o<?> sampler;
        q upstream;

        SamplePublisherSubscriber(p<? super T> pVar, o<?> oVar) {
            this.downstream = pVar;
            this.sampler = oVar;
        }

        public void a() {
            this.upstream.cancel();
            b();
        }

        /* access modifiers changed from: package-private */
        public abstract void b();

        /* access modifiers changed from: package-private */
        public void c() {
            Object andSet = getAndSet((Object) null);
            if (andSet == null) {
                return;
            }
            if (this.requested.get() != 0) {
                this.downstream.onNext(andSet);
                b.e(this.requested, 1);
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            this.upstream.cancel();
        }

        public void d(Throwable th2) {
            this.upstream.cancel();
            this.downstream.onError(th2);
        }

        /* access modifiers changed from: package-private */
        public abstract void e();

        /* access modifiers changed from: package-private */
        public void f(q qVar) {
            SubscriptionHelper.setOnce(this.other, qVar, Long.MAX_VALUE);
        }

        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            b();
        }

        public void onError(Throwable th2) {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            lazySet(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new a(this));
                    qVar.request(Long.MAX_VALUE);
                }
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
            }
        }
    }

    static final class a<T> implements io.reactivex.o<Object> {

        /* renamed from: a  reason: collision with root package name */
        final SamplePublisherSubscriber<T> f88448a;

        a(SamplePublisherSubscriber<T> samplePublisherSubscriber) {
            this.f88448a = samplePublisherSubscriber;
        }

        public void onComplete() {
            this.f88448a.a();
        }

        public void onError(Throwable th2) {
            this.f88448a.d(th2);
        }

        public void onNext(Object obj) {
            this.f88448a.e();
        }

        public void onSubscribe(q qVar) {
            this.f88448a.f(qVar);
        }
    }

    public FlowableSamplePublisher(o<T> oVar, o<?> oVar2, boolean z10) {
        this.f88445b = oVar;
        this.f88446c = oVar2;
        this.f88447d = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        o<T> oVar;
        p pVar2;
        e eVar = new e(pVar);
        if (this.f88447d) {
            oVar = this.f88445b;
            pVar2 = new SampleMainEmitLast(eVar, this.f88446c);
        } else {
            oVar = this.f88445b;
            pVar2 = new SampleMainNoLast(eVar, this.f88446c);
        }
        oVar.subscribe(pVar2);
    }
}
