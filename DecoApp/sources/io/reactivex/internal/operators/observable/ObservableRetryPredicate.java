package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.g0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import ol.r;

public final class ObservableRetryPredicate<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super Throwable> f89375b;

    /* renamed from: c  reason: collision with root package name */
    final long f89376c;

    static final class RepeatObserver<T> extends AtomicInteger implements g0<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final g0<? super T> downstream;
        final r<? super Throwable> predicate;
        long remaining;
        final e0<? extends T> source;
        final SequentialDisposable upstream;

        RepeatObserver(g0<? super T> g0Var, long j10, r<? super Throwable> rVar, SequentialDisposable sequentialDisposable, e0<? extends T> e0Var) {
            this.downstream = g0Var;
            this.upstream = sequentialDisposable;
            this.source = e0Var;
            this.predicate = rVar;
            this.remaining = j10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.upstream.isDisposed()) {
                    this.source.subscribe(this);
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            }
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            long j10 = this.remaining;
            if (j10 != Long.MAX_VALUE) {
                this.remaining = j10 - 1;
            }
            if (j10 == 0) {
                this.downstream.onError(th2);
                return;
            }
            try {
                if (!this.predicate.test(th2)) {
                    this.downstream.onError(th2);
                } else {
                    a();
                }
            } catch (Throwable th3) {
                a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            this.upstream.replace(bVar);
        }
    }

    public ObservableRetryPredicate(z<T> zVar, long j10, r<? super Throwable> rVar) {
        super(zVar);
        this.f89375b = rVar;
        this.f89376c = j10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        g0Var.onSubscribe(sequentialDisposable);
        new RepeatObserver(g0Var, this.f89376c, this.f89375b, sequentialDisposable, this.f89489a).a();
    }
}
