package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.f;
import io.reactivex.l0;
import java.util.concurrent.atomic.AtomicReference;

public abstract class j<T> implements l0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<b> f90384a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final io.reactivex.internal.disposables.b f90385b = new io.reactivex.internal.disposables.b();

    public final void a(@NonNull b bVar) {
        a.g(bVar, "resource is null");
        this.f90385b.b(bVar);
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    public final void dispose() {
        if (DisposableHelper.dispose(this.f90384a)) {
            this.f90385b.dispose();
        }
    }

    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f90384a.get());
    }

    public final void onSubscribe(@NonNull b bVar) {
        if (f.c(this.f90384a, bVar, getClass())) {
            b();
        }
    }
}
