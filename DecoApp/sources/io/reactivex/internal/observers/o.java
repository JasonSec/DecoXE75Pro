package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import java.util.concurrent.atomic.AtomicReference;

public final class o<T> implements l0<T> {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<b> f88050a;

    /* renamed from: b  reason: collision with root package name */
    final l0<? super T> f88051b;

    public o(AtomicReference<b> atomicReference, l0<? super T> l0Var) {
        this.f88050a = atomicReference;
        this.f88051b = l0Var;
    }

    public void onError(Throwable th2) {
        this.f88051b.onError(th2);
    }

    public void onSubscribe(b bVar) {
        DisposableHelper.replace(this.f88050a, bVar);
    }

    public void onSuccess(T t10) {
        this.f88051b.onSuccess(t10);
    }
}
