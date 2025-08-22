package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import ol.f;

public interface s<T> {
    boolean a(@NonNull Throwable th2);

    void b(@Nullable f fVar);

    void c(@Nullable b bVar);

    boolean isDisposed();

    void onComplete();

    void onError(@NonNull Throwable th2);

    void onSuccess(@NonNull T t10);
}
