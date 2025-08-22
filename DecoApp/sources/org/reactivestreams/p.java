package org.reactivestreams;

public interface p<T> {
    void onComplete();

    void onError(Throwable th2);

    void onNext(T t10);

    void onSubscribe(q qVar);
}
