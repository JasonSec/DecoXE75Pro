package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;

public interface l0<T> {
    void onError(@NonNull Throwable th2);

    void onSubscribe(@NonNull b bVar);

    void onSuccess(@NonNull T t10);
}
