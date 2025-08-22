package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableToList<T, U extends Collection<? super T>> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final Callable<U> f88514c;

    static final class ToListSubscriber<T, U extends Collection<? super T>> extends DeferredScalarSubscription<U> implements o<T>, q {
        private static final long serialVersionUID = -8134157938864266736L;
        q upstream;

        /* JADX WARNING: type inference failed for: r2v0, types: [T, U] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        ToListSubscriber(org.reactivestreams.p<? super U> r1, U r2) {
            /*
                r0 = this;
                r0.<init>(r1)
                r0.value = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableToList.ToListSubscriber.<init>(org.reactivestreams.p, java.util.Collection):void");
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            complete(this.value);
        }

        public void onError(Throwable th2) {
            this.value = null;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            Collection collection = (Collection) this.value;
            if (collection != null) {
                collection.add(t10);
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

    public FlowableToList(j<T> jVar, Callable<U> callable) {
        super(jVar);
        this.f88514c = callable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        try {
            this.f88548b.k6(new ToListSubscriber(pVar, (Collection) a.g(this.f88514c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
