package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import io.reactivex.subscribers.e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableDebounceTimed<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88247c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88248d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88249e;

    static final class DebounceEmitter<T> extends AtomicReference<b> implements Runnable, b {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        final AtomicBoolean once = new AtomicBoolean();
        final DebounceTimedSubscriber<T> parent;
        final T value;

        DebounceEmitter(T t10, long j10, DebounceTimedSubscriber<T> debounceTimedSubscriber) {
            this.value = t10;
            this.idx = j10;
            this.parent = debounceTimedSubscriber;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.a(this.idx, this.value, this);
            }
        }

        public void b(b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        public void run() {
            a();
        }
    }

    static final class DebounceTimedSubscriber<T> extends AtomicLong implements o<T>, q {
        private static final long serialVersionUID = -9102637559663639004L;
        boolean done;
        final p<? super T> downstream;
        volatile long index;
        final long timeout;
        b timer;
        final TimeUnit unit;
        q upstream;
        final h0.c worker;

        DebounceTimedSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0.c cVar) {
            this.downstream = pVar;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10, T t10, DebounceEmitter<T> debounceEmitter) {
            if (j10 != this.index) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t10);
                io.reactivex.internal.util.b.e(this, 1);
                debounceEmitter.dispose();
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }

        public void cancel() {
            this.upstream.cancel();
            this.worker.dispose();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                b bVar = this.timer;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) bVar;
                if (debounceEmitter != null) {
                    debounceEmitter.a();
                }
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            b bVar = this.timer;
            if (bVar != null) {
                bVar.dispose();
            }
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        public void onNext(T t10) {
            if (!this.done) {
                long j10 = this.index + 1;
                this.index = j10;
                b bVar = this.timer;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t10, j10, this);
                this.timer = debounceEmitter;
                debounceEmitter.b(this.worker.schedule(debounceEmitter, this.timeout, this.unit));
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this, j10);
            }
        }
    }

    public FlowableDebounceTimed(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        super(jVar);
        this.f88247c = j10;
        this.f88248d = timeUnit;
        this.f88249e = h0Var;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new DebounceTimedSubscriber(new e(pVar), this.f88247c, this.f88248d, this.f88249e.createWorker()));
    }
}
