package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.f;
import java.util.concurrent.atomic.AtomicReference;

public abstract class d<T> implements g0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<b> f90376a = new AtomicReference<>();

    /* access modifiers changed from: protected */
    public void a() {
    }

    public final void dispose() {
        DisposableHelper.dispose(this.f90376a);
    }

    public final boolean isDisposed() {
        return this.f90376a.get() == DisposableHelper.DISPOSED;
    }

    public final void onSubscribe(@NonNull b bVar) {
        if (f.c(this.f90376a, bVar, getClass())) {
            a();
        }
    }
}
