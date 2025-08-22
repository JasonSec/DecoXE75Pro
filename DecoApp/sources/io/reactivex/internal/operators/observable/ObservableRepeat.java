package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRepeat<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89351b;

    static final class RepeatObserver<T> extends AtomicInteger implements g0<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final g0<? super T> downstream;
        long remaining;

        /* renamed from: sd  reason: collision with root package name */
        final SequentialDisposable f89352sd;
        final e0<? extends T> source;

        RepeatObserver(g0<? super T> g0Var, long j10, SequentialDisposable sequentialDisposable, e0<? extends T> e0Var) {
            this.downstream = g0Var;
            this.f89352sd = sequentialDisposable;
            this.source = e0Var;
            this.remaining = j10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f89352sd.isDisposed()) {
                    this.source.subscribe(this);
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            }
        }

        public void onComplete() {
            long j10 = this.remaining;
            if (j10 != Long.MAX_VALUE) {
                this.remaining = j10 - 1;
            }
            if (j10 != 0) {
                a();
            } else {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            this.f89352sd.replace(bVar);
        }
    }

    public ObservableRepeat(z<T> zVar, long j10) {
        super(zVar);
        this.f89351b = j10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        g0Var.onSubscribe(sequentialDisposable);
        long j10 = this.f89351b;
        long j11 = Long.MAX_VALUE;
        if (j10 != Long.MAX_VALUE) {
            j11 = j10 - 1;
        }
        new RepeatObserver(g0Var, j11, sequentialDisposable, this.f89489a).a();
    }
}
