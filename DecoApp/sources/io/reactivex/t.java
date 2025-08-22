package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;

public interface t<T> {
    void onComplete();

    void onError(@NonNull Throwable th2);

    void onSubscribe(@NonNull b bVar);

    void onSuccess(@NonNull T t10);
}
