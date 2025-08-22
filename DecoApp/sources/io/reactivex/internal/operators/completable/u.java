package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.internal.disposables.EmptyDisposable;

public final class u extends a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f88149a = new u();

    private u() {
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        dVar.onSubscribe(EmptyDisposable.NEVER);
    }
}
