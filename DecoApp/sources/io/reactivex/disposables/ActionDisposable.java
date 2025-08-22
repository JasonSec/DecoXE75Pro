package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.util.ExceptionHelper;
import ol.a;

final class ActionDisposable extends ReferenceDisposable<a> {
    private static final long serialVersionUID = -8219729196779211169L;

    ActionDisposable(a aVar) {
        super(aVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: b */
    public void a(@NonNull a aVar) {
        try {
            aVar.run();
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }
}
