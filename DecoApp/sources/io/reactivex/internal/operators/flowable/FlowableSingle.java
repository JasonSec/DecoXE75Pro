package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.NoSuchElementException;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableSingle<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final T f88467c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88468d;

    static final class SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements o<T> {
        private static final long serialVersionUID = -5526049321428043809L;
        final T defaultValue;
        boolean done;
        final boolean failOnEmpty;
        q upstream;

        SingleElementSubscriber(p<? super T> pVar, T t10, boolean z10) {
            super(pVar);
            this.defaultValue = t10;
            this.failOnEmpty = z10;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                T t10 = this.value;
                this.value = null;
                if (t10 == null) {
                    t10 = this.defaultValue;
                }
                if (t10 != null) {
                    complete(t10);
                } else if (this.failOnEmpty) {
                    this.downstream.onError(new NoSuchElementException());
                } else {
                    this.downstream.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                if (this.value != null) {
                    this.done = true;
                    this.upstream.cancel();
                    this.downstream.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.value = t10;
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableSingle(j<T> jVar, T t10, boolean z10) {
        super(jVar);
        this.f88467c = t10;
        this.f88468d = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new SingleElementSubscriber(pVar, this.f88467c, this.f88468d));
    }
}
