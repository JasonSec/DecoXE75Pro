package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.subscribers.e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableDebounce<T, U> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<U>> f88241c;

    static final class DebounceSubscriber<T, U> extends AtomicLong implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = 6725975399620862591L;
        final o<? super T, ? extends org.reactivestreams.o<U>> debounceSelector;
        final AtomicReference<b> debouncer = new AtomicReference<>();
        boolean done;
        final p<? super T> downstream;
        volatile long index;
        q upstream;

        static final class a<T, U> extends io.reactivex.subscribers.b<U> {

            /* renamed from: b  reason: collision with root package name */
            final DebounceSubscriber<T, U> f88242b;

            /* renamed from: c  reason: collision with root package name */
            final long f88243c;

            /* renamed from: d  reason: collision with root package name */
            final T f88244d;

            /* renamed from: e  reason: collision with root package name */
            boolean f88245e;

            /* renamed from: f  reason: collision with root package name */
            final AtomicBoolean f88246f = new AtomicBoolean();

            a(DebounceSubscriber<T, U> debounceSubscriber, long j10, T t10) {
                this.f88242b = debounceSubscriber;
                this.f88243c = j10;
                this.f88244d = t10;
            }

            /* access modifiers changed from: package-private */
            public void d() {
                if (this.f88246f.compareAndSet(false, true)) {
                    this.f88242b.a(this.f88243c, this.f88244d);
                }
            }

            public void onComplete() {
                if (!this.f88245e) {
                    this.f88245e = true;
                    d();
                }
            }

            public void onError(Throwable th2) {
                if (this.f88245e) {
                    io.reactivex.plugins.a.Y(th2);
                    return;
                }
                this.f88245e = true;
                this.f88242b.onError(th2);
            }

            public void onNext(U u10) {
                if (!this.f88245e) {
                    this.f88245e = true;
                    a();
                    d();
                }
            }
        }

        DebounceSubscriber(p<? super T> pVar, o<? super T, ? extends org.reactivestreams.o<U>> oVar) {
            this.downstream = pVar;
            this.debounceSelector = oVar;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10, T t10) {
            if (j10 != this.index) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t10);
                io.reactivex.internal.util.b.e(this, 1);
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }

        public void cancel() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.debouncer);
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                b bVar = this.debouncer.get();
                if (!DisposableHelper.isDisposed(bVar)) {
                    a aVar = (a) bVar;
                    if (aVar != null) {
                        aVar.d();
                    }
                    DisposableHelper.dispose(this.debouncer);
                    this.downstream.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                long j10 = this.index + 1;
                this.index = j10;
                b bVar = this.debouncer.get();
                if (bVar != null) {
                    bVar.dispose();
                }
                try {
                    org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.debounceSelector.apply(t10), "The publisher supplied is null");
                    a aVar = new a(this, j10, t10);
                    if (androidx.camera.view.o.a(this.debouncer, bVar, aVar)) {
                        oVar.subscribe(aVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    this.downstream.onError(th2);
                }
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

    public FlowableDebounce(j<T> jVar, o<? super T, ? extends org.reactivestreams.o<U>> oVar) {
        super(jVar);
        this.f88241c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new DebounceSubscriber(new e(pVar), this.f88241c));
    }
}
