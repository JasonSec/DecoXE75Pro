package io.reactivex.disposables;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class d implements b {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<b> f87939a;

    public d() {
        this.f87939a = new AtomicReference<>();
    }

    public d(@Nullable b bVar) {
        this.f87939a = new AtomicReference<>(bVar);
    }

    @Nullable
    public b a() {
        b bVar = this.f87939a.get();
        return bVar == DisposableHelper.DISPOSED ? c.a() : bVar;
    }

    public boolean b(@Nullable b bVar) {
        return DisposableHelper.replace(this.f87939a, bVar);
    }

    public boolean c(@Nullable b bVar) {
        return DisposableHelper.set(this.f87939a, bVar);
    }

    public void dispose() {
        DisposableHelper.dispose(this.f87939a);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f87939a.get());
    }
}
