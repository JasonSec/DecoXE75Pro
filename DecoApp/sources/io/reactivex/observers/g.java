package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.f;
import java.util.concurrent.atomic.AtomicReference;

public abstract class g implements d, b {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<b> f90378a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final io.reactivex.internal.disposables.b f90379b = new io.reactivex.internal.disposables.b();

    public final void a(@NonNull b bVar) {
        a.g(bVar, "resource is null");
        this.f90379b.b(bVar);
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    public final void dispose() {
        if (DisposableHelper.dispose(this.f90378a)) {
            this.f90379b.dispose();
        }
    }

    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f90378a.get());
    }

    public final void onSubscribe(@NonNull b bVar) {
        if (f.c(this.f90378a, bVar, getClass())) {
            b();
        }
    }
}
