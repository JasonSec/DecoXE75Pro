package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableConcatArray extends a {

    /* renamed from: a  reason: collision with root package name */
    final g[] f88066a;

    static final class ConcatInnerObserver extends AtomicInteger implements d {
        private static final long serialVersionUID = -7965400327305809232L;
        final d downstream;
        int index;

        /* renamed from: sd  reason: collision with root package name */
        final SequentialDisposable f88067sd = new SequentialDisposable();
        final g[] sources;

        ConcatInnerObserver(d dVar, g[] gVarArr) {
            this.downstream = dVar;
            this.sources = gVarArr;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f88067sd.isDisposed() && getAndIncrement() == 0) {
                g[] gVarArr = this.sources;
                while (!this.f88067sd.isDisposed()) {
                    int i10 = this.index;
                    this.index = i10 + 1;
                    if (i10 == gVarArr.length) {
                        this.downstream.onComplete();
                        return;
                    }
                    gVarArr[i10].e(this);
                    if (decrementAndGet() == 0) {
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
            this.f88067sd.replace(bVar);
        }
    }

    public CompletableConcatArray(g[] gVarArr) {
        this.f88066a = gVarArr;
    }

    public void M0(d dVar) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(dVar, this.f88066a);
        dVar.onSubscribe(concatInnerObserver.f88067sd);
        concatInnerObserver.a();
    }
}
