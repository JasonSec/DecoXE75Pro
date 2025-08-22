package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.subscribers.e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableWithLatestFrom<T, U, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final c<? super T, ? super U, ? extends R> f88535c;

    /* renamed from: d  reason: collision with root package name */
    final o<? extends U> f88536d;

    static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements pl.a<T>, q {
        private static final long serialVersionUID = -312246233408980075L;
        final c<? super T, ? super U, ? extends R> combiner;
        final p<? super R> downstream;
        final AtomicReference<q> other = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<q> upstream = new AtomicReference<>();

        WithLatestFromSubscriber(p<? super R> pVar, c<? super T, ? super U, ? extends R> cVar) {
            this.downstream = pVar;
            this.combiner = cVar;
        }

        public void a(Throwable th2) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(th2);
        }

        public boolean b(q qVar) {
            return SubscriptionHelper.setOnce(this.other, qVar);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }

        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!p(t10)) {
                this.upstream.get().request(1);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, qVar);
        }

        public boolean p(T t10) {
            Object obj = get();
            if (obj != null) {
                try {
                    this.downstream.onNext(io.reactivex.internal.functions.a.g(this.combiner.apply(t10, obj), "The combiner returned a null value"));
                    return true;
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    this.downstream.onError(th2);
                }
            }
            return false;
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j10);
        }
    }

    final class a implements io.reactivex.o<U> {

        /* renamed from: a  reason: collision with root package name */
        private final WithLatestFromSubscriber<T, U, R> f88537a;

        a(WithLatestFromSubscriber<T, U, R> withLatestFromSubscriber) {
            this.f88537a = withLatestFromSubscriber;
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
            this.f88537a.a(th2);
        }

        public void onNext(U u10) {
            this.f88537a.lazySet(u10);
        }

        public void onSubscribe(q qVar) {
            if (this.f88537a.b(qVar)) {
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableWithLatestFrom(j<T> jVar, c<? super T, ? super U, ? extends R> cVar, o<? extends U> oVar) {
        super(jVar);
        this.f88535c = cVar;
        this.f88536d = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        e eVar = new e(pVar);
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(eVar, this.f88535c);
        eVar.onSubscribe(withLatestFromSubscriber);
        this.f88536d.subscribe(new a(withLatestFromSubscriber));
        this.f88548b.k6(withLatestFromSubscriber);
    }
}
