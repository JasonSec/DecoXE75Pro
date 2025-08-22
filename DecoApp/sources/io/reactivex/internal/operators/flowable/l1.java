package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import java.util.Iterator;
import ol.c;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class l1<T, U, V> extends a<T, V> {

    /* renamed from: c  reason: collision with root package name */
    final Iterable<U> f88757c;

    /* renamed from: d  reason: collision with root package name */
    final c<? super T, ? super U, ? extends V> f88758d;

    static final class a<T, U, V> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super V> f88759a;

        /* renamed from: b  reason: collision with root package name */
        final Iterator<U> f88760b;

        /* renamed from: c  reason: collision with root package name */
        final c<? super T, ? super U, ? extends V> f88761c;

        /* renamed from: d  reason: collision with root package name */
        q f88762d;

        /* renamed from: e  reason: collision with root package name */
        boolean f88763e;

        a(p<? super V> pVar, Iterator<U> it2, c<? super T, ? super U, ? extends V> cVar) {
            this.f88759a = pVar;
            this.f88760b = it2;
            this.f88761c = cVar;
        }

        /* access modifiers changed from: package-private */
        public void a(Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            this.f88763e = true;
            this.f88762d.cancel();
            this.f88759a.onError(th2);
        }

        public void cancel() {
            this.f88762d.cancel();
        }

        public void onComplete() {
            if (!this.f88763e) {
                this.f88763e = true;
                this.f88759a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88763e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88763e = true;
            this.f88759a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88763e) {
                try {
                    try {
                        this.f88759a.onNext(io.reactivex.internal.functions.a.g(this.f88761c.apply(t10, io.reactivex.internal.functions.a.g(this.f88760b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                        try {
                            if (!this.f88760b.hasNext()) {
                                this.f88763e = true;
                                this.f88762d.cancel();
                                this.f88759a.onComplete();
                            }
                        } catch (Throwable th2) {
                            a(th2);
                        }
                    } catch (Throwable th3) {
                        a(th3);
                    }
                } catch (Throwable th4) {
                    a(th4);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88762d, qVar)) {
                this.f88762d = qVar;
                this.f88759a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88762d.request(j10);
        }
    }

    public l1(j<T> jVar, Iterable<U> iterable, c<? super T, ? super U, ? extends V> cVar) {
        super(jVar);
        this.f88757c = iterable;
        this.f88758d = cVar;
    }

    public void l6(p<? super V> pVar) {
        try {
            Iterator it2 = (Iterator) io.reactivex.internal.functions.a.g(this.f88757c.iterator(), "The iterator returned by other is null");
            try {
                if (!it2.hasNext()) {
                    EmptySubscription.complete(pVar);
                } else {
                    this.f88548b.k6(new a(pVar, it2, this.f88758d));
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptySubscription.error(th2, pVar);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            EmptySubscription.error(th3, pVar);
        }
    }
}
