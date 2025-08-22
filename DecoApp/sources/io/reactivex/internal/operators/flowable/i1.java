package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.q;
import pl.b;

public final class i1<T, U extends Collection<? super T>> extends i0<U> implements b<U> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88653a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<U> f88654b;

    static final class a<T, U extends Collection<? super T>> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super U> f88655a;

        /* renamed from: b  reason: collision with root package name */
        q f88656b;

        /* renamed from: c  reason: collision with root package name */
        U f88657c;

        a(l0<? super U> l0Var, U u10) {
            this.f88655a = l0Var;
            this.f88657c = u10;
        }

        public void dispose() {
            this.f88656b.cancel();
            this.f88656b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88656b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88656b = SubscriptionHelper.CANCELLED;
            this.f88655a.onSuccess(this.f88657c);
        }

        public void onError(Throwable th2) {
            this.f88657c = null;
            this.f88656b = SubscriptionHelper.CANCELLED;
            this.f88655a.onError(th2);
        }

        public void onNext(T t10) {
            this.f88657c.add(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88656b, qVar)) {
                this.f88656b = qVar;
                this.f88655a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public i1(j<T> jVar) {
        this(jVar, ArrayListSupplier.asCallable());
    }

    public i1(j<T> jVar, Callable<U> callable) {
        this.f88653a = jVar;
        this.f88654b = callable;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super U> l0Var) {
        try {
            this.f88653a.k6(new a(l0Var, (Collection) io.reactivex.internal.functions.a.g(this.f88654b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }

    public j<U> h() {
        return io.reactivex.plugins.a.P(new FlowableToList(this.f88653a, this.f88654b));
    }
}
