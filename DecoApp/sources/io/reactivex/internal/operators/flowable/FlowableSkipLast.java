package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import java.util.ArrayDeque;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableSkipLast<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final int f88469c;

    static final class SkipLastSubscriber<T> extends ArrayDeque<T> implements o<T>, q {
        private static final long serialVersionUID = -3807491841935125653L;
        final p<? super T> downstream;
        final int skip;
        q upstream;

        SkipLastSubscriber(p<? super T> pVar, int i10) {
            super(i10);
            this.downstream = pVar;
            this.skip = i10;
        }

        public void cancel() {
            this.upstream.cancel();
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (this.skip == size()) {
                this.downstream.onNext(poll());
            } else {
                this.upstream.request(1);
            }
            offer(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.upstream.request(j10);
        }
    }

    public FlowableSkipLast(j<T> jVar, int i10) {
        super(jVar);
        this.f88469c = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new SkipLastSubscriber(pVar, this.f88469c));
    }
}
