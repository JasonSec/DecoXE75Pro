package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscribers.b;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.j;
import java.util.Collection;
import java.util.concurrent.Callable;
import ol.o;
import org.reactivestreams.p;

public final class t<T, K> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, K> f88817c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<? extends Collection<? super K>> f88818d;

    static final class a<T, K> extends b<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final Collection<? super K> f88819f;

        /* renamed from: g  reason: collision with root package name */
        final o<? super T, K> f88820g;

        a(p<? super T> pVar, o<? super T, K> oVar, Collection<? super K> collection) {
            super(pVar);
            this.f88820g = oVar;
            this.f88819f = collection;
        }

        public void clear() {
            this.f88819f.clear();
            super.clear();
        }

        public void onComplete() {
            if (!this.f90295d) {
                this.f90295d = true;
                this.f88819f.clear();
                this.f90292a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f90295d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f90295d = true;
            this.f88819f.clear();
            this.f90292a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f90295d) {
                if (this.f90296e == 0) {
                    try {
                        if (this.f88819f.add(io.reactivex.internal.functions.a.g(this.f88820g.apply(t10), "The keySelector returned a null key"))) {
                            this.f90292a.onNext(t10);
                        } else {
                            this.f90293b.request(1);
                        }
                    } catch (Throwable th2) {
                        d(th2);
                    }
                } else {
                    this.f90292a.onNext(null);
                }
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll;
            while (true) {
                poll = this.f90294c.poll();
                if (poll == null || this.f88819f.add(io.reactivex.internal.functions.a.g(this.f88820g.apply(poll), "The keySelector returned a null key"))) {
                    return poll;
                }
                if (this.f90296e == 2) {
                    this.f90293b.request(1);
                }
            }
            return poll;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public t(j<T> jVar, o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        super(jVar);
        this.f88817c = oVar;
        this.f88818d = callable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        try {
            this.f88548b.k6(new a(pVar, this.f88817c, (Collection) io.reactivex.internal.functions.a.g(this.f88818d.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
