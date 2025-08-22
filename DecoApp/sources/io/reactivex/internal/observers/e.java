package io.reactivex.internal.observers;

public final class e<T> extends c<T> {
    public void onError(Throwable th2) {
        this.f88006a = null;
        this.f88007b = th2;
        countDown();
    }

    public void onNext(T t10) {
        this.f88006a = t10;
    }
}
