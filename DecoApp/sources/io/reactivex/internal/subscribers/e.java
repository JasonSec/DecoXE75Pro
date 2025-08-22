package io.reactivex.internal.subscribers;

public final class e<T> extends c<T> {
    public void onError(Throwable th2) {
        this.f90297a = null;
        this.f90298b = th2;
        countDown();
    }

    public void onNext(T t10) {
        this.f90297a = t10;
    }
}
