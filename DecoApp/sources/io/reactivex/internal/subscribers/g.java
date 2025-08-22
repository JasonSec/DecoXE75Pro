package io.reactivex.internal.subscribers;

public interface g<T> {
    void a(InnerQueuedSubscriber<T> innerQueuedSubscriber, T t10);

    void b(InnerQueuedSubscriber<T> innerQueuedSubscriber);

    void c(InnerQueuedSubscriber<T> innerQueuedSubscriber, Throwable th2);

    void drain();
}
