package io.reactivex.internal.util;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.l0;
import io.reactivex.o;
import io.reactivex.plugins.a;
import io.reactivex.t;
import org.reactivestreams.p;
import org.reactivestreams.q;

public enum EmptyComponent implements o<Object>, g0<Object>, t<Object>, l0<Object>, d, q, b {
    INSTANCE;

    public static <T> g0<T> asObserver() {
        return INSTANCE;
    }

    public static <T> p<T> asSubscriber() {
        return INSTANCE;
    }

    public void cancel() {
    }

    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    public void onComplete() {
    }

    public void onError(Throwable th2) {
        a.Y(th2);
    }

    public void onNext(Object obj) {
    }

    public void onSubscribe(b bVar) {
        bVar.dispose();
    }

    public void onSubscribe(q qVar) {
        qVar.cancel();
    }

    public void onSuccess(Object obj) {
    }

    public void request(long j10) {
    }
}
