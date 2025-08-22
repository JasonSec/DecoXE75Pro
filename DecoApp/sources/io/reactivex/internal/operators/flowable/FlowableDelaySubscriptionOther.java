package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableDelaySubscriptionOther<T, U> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T> f88250b;

    /* renamed from: c  reason: collision with root package name */
    final o<U> f88251c;

    static final class MainSubscriber<T> extends AtomicLong implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = 2259811067697317255L;
        final p<? super T> downstream;
        final o<? extends T> main;
        final MainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        final AtomicReference<q> upstream = new AtomicReference<>();

        final class OtherSubscriber extends AtomicReference<q> implements io.reactivex.o<Object> {
            private static final long serialVersionUID = -3892798459447644106L;

            OtherSubscriber() {
            }

            public void onComplete() {
                if (((q) get()) != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.a();
                }
            }

            public void onError(Throwable th2) {
                if (((q) get()) != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.downstream.onError(th2);
                } else {
                    a.Y(th2);
                }
            }

            public void onNext(Object obj) {
                q qVar = (q) get();
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (qVar != subscriptionHelper) {
                    lazySet(subscriptionHelper);
                    qVar.cancel();
                    MainSubscriber.this.a();
                }
            }

            public void onSubscribe(q qVar) {
                if (SubscriptionHelper.setOnce(this, qVar)) {
                    qVar.request(Long.MAX_VALUE);
                }
            }
        }

        MainSubscriber(p<? super T> pVar, o<? extends T> oVar) {
            this.downstream = pVar;
            this.main = oVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.main.subscribe(this);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            SubscriptionHelper.cancel(this.upstream);
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this, qVar);
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                SubscriptionHelper.deferredRequest(this.upstream, this, j10);
            }
        }
    }

    public FlowableDelaySubscriptionOther(o<? extends T> oVar, o<U> oVar2) {
        this.f88250b = oVar;
        this.f88251c = oVar2;
    }

    public void l6(p<? super T> pVar) {
        MainSubscriber mainSubscriber = new MainSubscriber(pVar, this.f88250b);
        pVar.onSubscribe(mainSubscriber);
        this.f88251c.subscribe(mainSubscriber.other);
    }
}
