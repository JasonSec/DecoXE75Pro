package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.f;

public abstract class a<T> implements g0<T> {

    /* renamed from: a  reason: collision with root package name */
    private b f90373a;

    /* access modifiers changed from: protected */
    public final void a() {
        b bVar = this.f90373a;
        this.f90373a = DisposableHelper.DISPOSED;
        bVar.dispose();
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    public final void onSubscribe(@NonNull b bVar) {
        if (f.e(this.f90373a, bVar, getClass())) {
            this.f90373a = bVar;
            b();
        }
    }
}
