package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;

public interface g0<T> {
    void onComplete();

    void onError(@NonNull Throwable th2);

    void onNext(@NonNull T t10);

    void onSubscribe(@NonNull b bVar);
}
