package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.j;
import java.util.concurrent.Callable;
import ol.o;
import org.reactivestreams.p;

public final class FlowableMapNotification<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends R> f88344c;

    /* renamed from: d  reason: collision with root package name */
    final o<? super Throwable, ? extends R> f88345d;

    /* renamed from: e  reason: collision with root package name */
    final Callable<? extends R> f88346e;

    static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
        private static final long serialVersionUID = 2757120512858778108L;
        final Callable<? extends R> onCompleteSupplier;
        final o<? super Throwable, ? extends R> onErrorMapper;
        final o<? super T, ? extends R> onNextMapper;

        MapNotificationSubscriber(p<? super R> pVar, o<? super T, ? extends R> oVar, o<? super Throwable, ? extends R> oVar2, Callable<? extends R> callable) {
            super(pVar);
            this.onNextMapper = oVar;
            this.onErrorMapper = oVar2;
            this.onCompleteSupplier = callable;
        }

        public void onComplete() {
            try {
                complete(a.g(this.onCompleteSupplier.call(), "The onComplete publisher returned is null"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }

        public void onError(Throwable th2) {
            try {
                complete(a.g(this.onErrorMapper.apply(th2), "The onError publisher returned is null"));
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        public void onNext(T t10) {
            try {
                Object g10 = a.g(this.onNextMapper.apply(t10), "The onNext publisher returned is null");
                this.produced++;
                this.downstream.onNext(g10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }
    }

    public FlowableMapNotification(j<T> jVar, o<? super T, ? extends R> oVar, o<? super Throwable, ? extends R> oVar2, Callable<? extends R> callable) {
        super(jVar);
        this.f88344c = oVar;
        this.f88345d = oVar2;
        this.f88346e = callable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f88548b.k6(new MapNotificationSubscriber(pVar, this.f88344c, this.f88345d, this.f88346e));
    }
}
