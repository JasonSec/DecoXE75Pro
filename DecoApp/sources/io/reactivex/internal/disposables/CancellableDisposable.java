package io.reactivex.internal.disposables;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.a;
import java.util.concurrent.atomic.AtomicReference;
import ol.f;

public final class CancellableDisposable extends AtomicReference<f> implements b {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(f fVar) {
        super(fVar);
    }

    public void dispose() {
        f fVar;
        if (get() != null && (fVar = (f) getAndSet((Object) null)) != null) {
            try {
                fVar.cancel();
            } catch (Exception e10) {
                a.b(e10);
                io.reactivex.plugins.a.Y(e10);
            }
        }
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
