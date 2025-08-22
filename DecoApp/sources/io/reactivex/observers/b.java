package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.d;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.f;
import java.util.concurrent.atomic.AtomicReference;

public abstract class b implements d, io.reactivex.disposables.b {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.b> f90374a = new AtomicReference<>();

    /* access modifiers changed from: protected */
    public void a() {
    }

    public final void dispose() {
        DisposableHelper.dispose(this.f90374a);
    }

    public final boolean isDisposed() {
        return this.f90374a.get() == DisposableHelper.DISPOSED;
    }

    public final void onSubscribe(@NonNull io.reactivex.disposables.b bVar) {
        if (f.c(this.f90374a, bVar, getClass())) {
            a();
        }
    }
}
