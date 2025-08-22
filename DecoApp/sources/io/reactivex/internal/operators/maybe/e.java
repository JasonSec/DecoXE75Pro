package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.Callable;

public final class e<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends w<? extends T>> f89009a;

    public e(Callable<? extends w<? extends T>> callable) {
        this.f89009a = callable;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        try {
            ((w) a.g(this.f89009a.call(), "The maybeSupplier returned a null MaybeSource")).a(tVar);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (t<?>) tVar);
        }
    }
}
