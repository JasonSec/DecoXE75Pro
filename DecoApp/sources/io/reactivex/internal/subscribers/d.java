package io.reactivex.internal.subscribers;

import io.reactivex.plugins.a;

public final class d<T> extends c<T> {
    public void onError(Throwable th2) {
        if (this.f90297a == null) {
            this.f90298b = th2;
        } else {
            a.Y(th2);
        }
        countDown();
    }

    public void onNext(T t10) {
        if (this.f90297a == null) {
            this.f90297a = t10;
            this.f90299c.cancel();
            countDown();
        }
    }
}
