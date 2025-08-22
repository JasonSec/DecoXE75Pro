package io.reactivex.internal.observers;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import org.reactivestreams.q;

public final class p<T> implements d, q {

    /* renamed from: a  reason: collision with root package name */
    final org.reactivestreams.p<? super T> f88052a;

    /* renamed from: b  reason: collision with root package name */
    b f88053b;

    public p(org.reactivestreams.p<? super T> pVar) {
        this.f88052a = pVar;
    }

    public void cancel() {
        this.f88053b.dispose();
    }

    public void onComplete() {
        this.f88052a.onComplete();
    }

    public void onError(Throwable th2) {
        this.f88052a.onError(th2);
    }

    public void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.f88053b, bVar)) {
            this.f88053b = bVar;
            this.f88052a.onSubscribe(this);
        }
    }

    public void request(long j10) {
    }
}
