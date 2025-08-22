package io.netty.util.concurrent;

public interface ProgressivePromise<V> extends Promise<V>, ProgressiveFuture<V> {
    ProgressivePromise<V> addListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener);

    ProgressivePromise<V> addListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr);

    ProgressivePromise<V> await() throws InterruptedException;

    ProgressivePromise<V> awaitUninterruptibly();

    ProgressivePromise<V> removeListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener);

    ProgressivePromise<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr);

    ProgressivePromise<V> setFailure(Throwable th2);

    ProgressivePromise<V> setProgress(long j10, long j11);

    ProgressivePromise<V> setSuccess(V v10);

    ProgressivePromise<V> sync() throws InterruptedException;

    ProgressivePromise<V> syncUninterruptibly();

    boolean tryProgress(long j10, long j11);
}
