package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import ol.o;

public final class MaybeFlatMapBiSelector<T, U, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends w<? extends U>> f88929b;

    /* renamed from: c  reason: collision with root package name */
    final c<? super T, ? super U, ? extends R> f88930c;

    static final class FlatMapBiMainObserver<T, U, R> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final o<? super T, ? extends w<? extends U>> f88931a;

        /* renamed from: b  reason: collision with root package name */
        final InnerObserver<T, U, R> f88932b;

        static final class InnerObserver<T, U, R> extends AtomicReference<b> implements t<U> {
            private static final long serialVersionUID = -2897979525538174559L;
            final t<? super R> downstream;
            final c<? super T, ? super U, ? extends R> resultSelector;
            T value;

            InnerObserver(t<? super R> tVar, c<? super T, ? super U, ? extends R> cVar) {
                this.downstream = tVar;
                this.resultSelector = cVar;
            }

            public void onComplete() {
                this.downstream.onComplete();
            }

            public void onError(Throwable th2) {
                this.downstream.onError(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            public void onSuccess(U u10) {
                T t10 = this.value;
                this.value = null;
                try {
                    this.downstream.onSuccess(a.g(this.resultSelector.apply(t10, u10), "The resultSelector returned a null value"));
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.downstream.onError(th2);
                }
            }
        }

        FlatMapBiMainObserver(t<? super R> tVar, o<? super T, ? extends w<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar) {
            this.f88932b = new InnerObserver<>(tVar, cVar);
            this.f88931a = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this.f88932b);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) this.f88932b.get());
        }

        public void onComplete() {
            this.f88932b.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88932b.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this.f88932b, bVar)) {
                this.f88932b.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                w wVar = (w) a.g(this.f88931a.apply(t10), "The mapper returned a null MaybeSource");
                if (DisposableHelper.replace(this.f88932b, (b) null)) {
                    InnerObserver<T, U, R> innerObserver = this.f88932b;
                    innerObserver.value = t10;
                    wVar.a(innerObserver);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f88932b.downstream.onError(th2);
            }
        }
    }

    public MaybeFlatMapBiSelector(w<T> wVar, o<? super T, ? extends w<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar) {
        super(wVar);
        this.f88929b = oVar;
        this.f88930c = cVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        this.f88987a.a(new FlatMapBiMainObserver(tVar, this.f88929b, this.f88930c));
    }
}
