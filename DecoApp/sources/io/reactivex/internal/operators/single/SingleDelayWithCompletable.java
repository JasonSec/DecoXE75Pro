package io.reactivex.internal.operators.single;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.o;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDelayWithCompletable<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f89997a;

    /* renamed from: b  reason: collision with root package name */
    final g f89998b;

    static final class OtherObserver<T> extends AtomicReference<b> implements d, b {
        private static final long serialVersionUID = -8565274649390031272L;
        final l0<? super T> downstream;
        final o0<T> source;

        OtherObserver(l0<? super T> l0Var, o0<T> o0Var) {
            this.downstream = l0Var;
            this.source = o0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.source.a(new o(this, this.downstream));
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    public SingleDelayWithCompletable(o0<T> o0Var, g gVar) {
        this.f89997a = o0Var;
        this.f89998b = gVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f89998b.e(new OtherObserver(l0Var, this.f89997a));
    }
}
