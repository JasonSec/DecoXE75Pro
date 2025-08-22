package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSwitchIfEmpty<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final w<? extends T> f88961b;

    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<b> implements t<T>, b {
        private static final long serialVersionUID = -2223459372976438024L;
        final t<? super T> downstream;
        final w<? extends T> other;

        static final class a<T> implements t<T> {

            /* renamed from: a  reason: collision with root package name */
            final t<? super T> f88962a;

            /* renamed from: b  reason: collision with root package name */
            final AtomicReference<b> f88963b;

            a(t<? super T> tVar, AtomicReference<b> atomicReference) {
                this.f88962a = tVar;
                this.f88963b = atomicReference;
            }

            public void onComplete() {
                this.f88962a.onComplete();
            }

            public void onError(Throwable th2) {
                this.f88962a.onError(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this.f88963b, bVar);
            }

            public void onSuccess(T t10) {
                this.f88962a.onSuccess(t10);
            }
        }

        SwitchIfEmptyMaybeObserver(t<? super T> tVar, w<? extends T> wVar) {
            this.downstream = tVar;
            this.other = wVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            b bVar = (b) get();
            if (bVar != DisposableHelper.DISPOSED && compareAndSet(bVar, (Object) null)) {
                this.other.a(new a(this.downstream, this));
            }
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }
    }

    public MaybeSwitchIfEmpty(w<T> wVar, w<? extends T> wVar2) {
        super(wVar);
        this.f88961b = wVar2;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new SwitchIfEmptyMaybeObserver(tVar, this.f88961b));
    }
}
