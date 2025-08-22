package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.f;
import io.reactivex.t;
import java.util.concurrent.atomic.AtomicReference;

public abstract class c<T> implements t<T>, b {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<b> f90375a = new AtomicReference<>();

    /* access modifiers changed from: protected */
    public void a() {
    }

    public final void dispose() {
        DisposableHelper.dispose(this.f90375a);
    }

    public final boolean isDisposed() {
        return this.f90375a.get() == DisposableHelper.DISPOSED;
    }

    public final void onSubscribe(@NonNull b bVar) {
        if (f.c(this.f90375a, bVar, getClass())) {
            a();
        }
    }
}
