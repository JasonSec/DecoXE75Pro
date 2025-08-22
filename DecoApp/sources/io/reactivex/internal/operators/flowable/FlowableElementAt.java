package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.NoSuchElementException;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableElementAt<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88253c;

    /* renamed from: d  reason: collision with root package name */
    final T f88254d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88255e;

    static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements o<T> {
        private static final long serialVersionUID = 4066607327284737757L;
        long count;
        final T defaultValue;
        boolean done;
        final boolean errorOnFewer;
        final long index;
        q upstream;

        ElementAtSubscriber(p<? super T> pVar, long j10, T t10, boolean z10) {
            super(pVar);
            this.index = j10;
            this.defaultValue = t10;
            this.errorOnFewer = z10;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                T t10 = this.defaultValue;
                if (t10 != null) {
                    complete(t10);
                } else if (this.errorOnFewer) {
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
                long j10 = this.count;
                if (j10 == this.index) {
                    this.done = true;
                    this.upstream.cancel();
                    complete(t10);
                    return;
                }
                this.count = j10 + 1;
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

    public FlowableElementAt(j<T> jVar, long j10, T t10, boolean z10) {
        super(jVar);
        this.f88253c = j10;
        this.f88254d = t10;
        this.f88255e = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new ElementAtSubscriber(pVar, this.f88253c, this.f88254d, this.f88255e));
    }
}
