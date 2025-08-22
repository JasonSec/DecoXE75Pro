package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableAndThenCompletable extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88054a;

    /* renamed from: b  reason: collision with root package name */
    final g f88055b;

    static final class SourceObserver extends AtomicReference<b> implements d, b {
        private static final long serialVersionUID = -4101678820158072998L;
        final d actualObserver;
        final g next;

        SourceObserver(d dVar, g gVar) {
            this.actualObserver = dVar;
            this.next = gVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.next.e(new a(this, this.actualObserver));
        }

        public void onError(Throwable th2) {
            this.actualObserver.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actualObserver.onSubscribe(this);
            }
        }
    }

    static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<b> f88056a;

        /* renamed from: b  reason: collision with root package name */
        final d f88057b;

        a(AtomicReference<b> atomicReference, d dVar) {
            this.f88056a = atomicReference;
            this.f88057b = dVar;
        }

        public void onComplete() {
            this.f88057b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88057b.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this.f88056a, bVar);
        }
    }

    public CompletableAndThenCompletable(g gVar, g gVar2) {
        this.f88054a = gVar;
        this.f88055b = gVar2;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88054a.e(new SourceObserver(dVar, this.f88055b));
    }
}
