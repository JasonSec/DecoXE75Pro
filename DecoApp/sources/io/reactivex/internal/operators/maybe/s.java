package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import io.reactivex.exceptions.a;
import io.reactivex.q;
import io.reactivex.t;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class s<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final Future<? extends T> f89075a;

    /* renamed from: b  reason: collision with root package name */
    final long f89076b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89077c;

    public s(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f89075a = future;
        this.f89076b = j10;
        this.f89077c = timeUnit;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        b b10 = c.b();
        tVar.onSubscribe(b10);
        if (!b10.isDisposed()) {
            try {
                long j10 = this.f89076b;
                Object obj = j10 <= 0 ? this.f89075a.get() : this.f89075a.get(j10, this.f89077c);
                if (b10.isDisposed()) {
                    return;
                }
                if (obj == null) {
                    tVar.onComplete();
                } else {
                    tVar.onSuccess(obj);
                }
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof ExecutionException) {
                    th = th.getCause();
                }
                a.b(th);
                if (!b10.isDisposed()) {
                    tVar.onError(th);
                }
            }
        }
    }
}
