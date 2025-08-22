package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.d;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableFlatMapCompletable<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends g> f88263c;

    /* renamed from: d  reason: collision with root package name */
    final int f88264d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88265e;

    static final class FlatMapCompletableMainSubscriber<T> extends BasicIntQueueSubscription<T> implements io.reactivex.o<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final p<? super T> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final o<? super T, ? extends g> mapper;
        final int maxConcurrency;
        final a set = new a();
        q upstream;

        final class InnerConsumer extends AtomicReference<b> implements d, b {
            private static final long serialVersionUID = 8606673141535671828L;

            InnerConsumer() {
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            public boolean isDisposed() {
                return DisposableHelper.isDisposed((b) get());
            }

            public void onComplete() {
                FlatMapCompletableMainSubscriber.this.b(this);
            }

            public void onError(Throwable th2) {
                FlatMapCompletableMainSubscriber.this.d(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        FlatMapCompletableMainSubscriber(p<? super T> pVar, o<? super T, ? extends g> oVar, boolean z10, int i10) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.delayErrors = z10;
            this.maxConcurrency = i10;
            lazySet(1);
        }

        /* access modifiers changed from: package-private */
        public void b(FlatMapCompletableMainSubscriber<T>.InnerConsumer innerConsumer) {
            this.set.c(innerConsumer);
            onComplete();
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
        }

        public void clear() {
        }

        /* access modifiers changed from: package-private */
        public void d(FlatMapCompletableMainSubscriber<T>.InnerConsumer innerConsumer, Throwable th2) {
            this.set.c(innerConsumer);
            onError(th2);
        }

        public boolean isEmpty() {
            return true;
        }

        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable terminate = this.errors.terminate();
                if (terminate != null) {
                    this.downstream.onError(terminate);
                } else {
                    this.downstream.onComplete();
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1);
            }
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (!this.delayErrors) {
                    cancel();
                    if (getAndSet(0) <= 0) {
                        return;
                    }
                } else if (decrementAndGet() != 0) {
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1);
                        return;
                    }
                    return;
                }
                this.downstream.onError(this.errors.terminate());
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            try {
                g gVar = (g) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerConsumer innerConsumer = new InnerConsumer();
                if (!this.cancelled && this.set.b(innerConsumer)) {
                    gVar.e(innerConsumer);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                int i10 = this.maxConcurrency;
                qVar.request(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i10);
            }
        }

        @Nullable
        public T poll() throws Exception {
            return null;
        }

        public void request(long j10) {
        }

        public int requestFusion(int i10) {
            return i10 & 2;
        }
    }

    public FlowableFlatMapCompletable(j<T> jVar, o<? super T, ? extends g> oVar, boolean z10, int i10) {
        super(jVar);
        this.f88263c = oVar;
        this.f88265e = z10;
        this.f88264d = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new FlatMapCompletableMainSubscriber(pVar, this.f88263c, this.f88265e, this.f88264d));
    }
}
