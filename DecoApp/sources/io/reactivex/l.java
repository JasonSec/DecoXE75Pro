package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import ol.f;

public interface l<T> extends i<T> {
    boolean a(@NonNull Throwable th2);

    void b(@Nullable f fVar);

    void c(@Nullable b bVar);

    long d();

    boolean isCancelled();

    @NonNull
    l<T> serialize();
}
