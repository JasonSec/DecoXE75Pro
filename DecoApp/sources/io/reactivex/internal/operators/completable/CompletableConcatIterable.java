package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableConcatIterable extends a {

    /* renamed from: a  reason: collision with root package name */
    final Iterable<? extends g> f88068a;

    static final class ConcatInnerObserver extends AtomicInteger implements d {
        private static final long serialVersionUID = -7965400327305809232L;
        final d downstream;

        /* renamed from: sd  reason: collision with root package name */
        final SequentialDisposable f88069sd = new SequentialDisposable();
        final Iterator<? extends g> sources;

        ConcatInnerObserver(d dVar, Iterator<? extends g> it2) {
            this.downstream = dVar;
            this.sources = it2;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f88069sd.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends g> it2 = this.sources;
                while (!this.f88069sd.isDisposed()) {
                    try {
                        if (!it2.hasNext()) {
                            this.downstream.onComplete();
                            return;
                        }
                        try {
                            ((g) io.reactivex.internal.functions.a.g(it2.next(), "The CompletableSource returned is null")).e(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            this.downstream.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        this.downstream.onError(th3);
                        return;
                    }
                }
            }
        }

        public void onComplete() {
            a();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f88069sd.replace(bVar);
        }
    }

    public CompletableConcatIterable(Iterable<? extends g> iterable) {
        this.f88068a = iterable;
    }

    public void M0(d dVar) {
        try {
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(dVar, (Iterator) io.reactivex.internal.functions.a.g(this.f88068a.iterator(), "The iterator returned is null"));
            dVar.onSubscribe(concatInnerObserver.f88069sd);
            concatInnerObserver.a();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, dVar);
        }
    }
}
