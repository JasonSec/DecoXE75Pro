package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.internal.disposables.EmptyDisposable;

public final class g extends a {

    /* renamed from: a  reason: collision with root package name */
    final Throwable f88124a;

    public g(Throwable th2) {
        this.f88124a = th2;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        EmptyDisposable.error(this.f88124a, dVar);
    }
}
