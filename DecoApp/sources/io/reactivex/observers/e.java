package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.f;
import io.reactivex.l0;
import java.util.concurrent.atomic.AtomicReference;

public abstract class e<T> implements l0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<b> f90377a = new AtomicReference<>();

    /* access modifiers changed from: protected */
    public void a() {
    }

    public final void dispose() {
        DisposableHelper.dispose(this.f90377a);
    }

    public final boolean isDisposed() {
        return this.f90377a.get() == DisposableHelper.DISPOSED;
    }

    public final void onSubscribe(@NonNull b bVar) {
        if (f.c(this.f90377a, bVar, getClass())) {
            a();
        }
    }
}
