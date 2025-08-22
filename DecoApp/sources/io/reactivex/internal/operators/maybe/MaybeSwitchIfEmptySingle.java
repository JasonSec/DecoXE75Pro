package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import pl.f;

public final class MaybeSwitchIfEmptySingle<T> extends i0<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88964a;

    /* renamed from: b  reason: collision with root package name */
    final o0<? extends T> f88965b;

    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<b> implements t<T>, b {
        private static final long serialVersionUID = 4603919676453758899L;
        final l0<? super T> downstream;
        final o0<? extends T> other;

        static final class a<T> implements l0<T> {

            /* renamed from: a  reason: collision with root package name */
            final l0<? super T> f88966a;

            /* renamed from: b  reason: collision with root package name */
            final AtomicReference<b> f88967b;

            a(l0<? super T> l0Var, AtomicReference<b> atomicReference) {
                this.f88966a = l0Var;
                this.f88967b = atomicReference;
            }

            public void onError(Throwable th2) {
                this.f88966a.onError(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this.f88967b, bVar);
            }

            public void onSuccess(T t10) {
                this.f88966a.onSuccess(t10);
            }
        }

        SwitchIfEmptyMaybeObserver(l0<? super T> l0Var, o0<? extends T> o0Var) {
            this.downstream = l0Var;
            this.other = o0Var;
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

    public MaybeSwitchIfEmptySingle(w<T> wVar, o0<? extends T> o0Var) {
        this.f88964a = wVar;
        this.f88965b = o0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f88964a.a(new SwitchIfEmptyMaybeObserver(l0Var, this.f88965b));
    }

    public w<T> source() {
        return this.f88964a;
    }
}
