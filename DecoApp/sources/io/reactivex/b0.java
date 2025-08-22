package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import ol.f;

public interface b0<T> extends i<T> {
    boolean a(@NonNull Throwable th2);

    void b(@Nullable f fVar);

    void c(@Nullable b bVar);

    boolean isDisposed();

    @NonNull
    b0<T> serialize();
}
