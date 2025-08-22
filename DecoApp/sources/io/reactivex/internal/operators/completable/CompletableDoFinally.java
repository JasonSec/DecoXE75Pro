package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableDoFinally extends a {

    /* renamed from: a  reason: collision with root package name */
    final g f88076a;

    /* renamed from: b  reason: collision with root package name */
    final ol.a f88077b;

    static final class DoFinallyObserver extends AtomicInteger implements d, b {
        private static final long serialVersionUID = 4109457741734051389L;
        final d downstream;
        final ol.a onFinally;
        b upstream;

        DoFinallyObserver(d dVar, ol.a aVar) {
            this.downstream = dVar;
            this.onFinally = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void dispose() {
            this.upstream.dispose();
            a();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            this.downstream.onComplete();
            a();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public CompletableDoFinally(g gVar, ol.a aVar) {
        this.f88076a = gVar;
        this.f88077b = aVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88076a.e(new DoFinallyObserver(dVar, this.f88077b));
    }
}
