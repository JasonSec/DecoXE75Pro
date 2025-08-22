package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.f;
import java.util.concurrent.atomic.AtomicReference;

public abstract class i<T> implements g0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<b> f90382a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final io.reactivex.internal.disposables.b f90383b = new io.reactivex.internal.disposables.b();

    public final void a(@NonNull b bVar) {
        a.g(bVar, "resource is null");
        this.f90383b.b(bVar);
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    public final void dispose() {
        if (DisposableHelper.dispose(this.f90382a)) {
            this.f90383b.dispose();
        }
    }

    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f90382a.get());
    }

    public final void onSubscribe(b bVar) {
        if (f.c(this.f90382a, bVar, getClass())) {
            b();
        }
    }
}
