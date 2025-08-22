package io.reactivex.internal.observers;

public interface j<T> {
    void a(InnerQueuedObserver<T> innerQueuedObserver, Throwable th2);

    void b(InnerQueuedObserver<T> innerQueuedObserver);

    void c(InnerQueuedObserver<T> innerQueuedObserver, T t10);

    void drain();
}
