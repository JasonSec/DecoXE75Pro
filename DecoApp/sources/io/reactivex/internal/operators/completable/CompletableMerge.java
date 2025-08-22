package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class CompletableMerge extends a {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends g> f88078a;

    /* renamed from: b  reason: collision with root package name */
    final int f88079b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f88080c;

    static final class CompletableMergeSubscriber extends AtomicInteger implements io.reactivex.o<g>, b {
        private static final long serialVersionUID = -2108443387387077490L;
        final boolean delayErrors;
        final d downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final int maxConcurrency;
        final io.reactivex.disposables.a set = new io.reactivex.disposables.a();
        q upstream;

        final class MergeInnerObserver extends AtomicReference<b> implements d, b {
            private static final long serialVersionUID = 251330541679988317L;

            MergeInnerObserver() {
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            public boolean isDisposed() {
                return DisposableHelper.isDisposed((b) get());
            }

            public void onComplete() {
                CompletableMergeSubscriber.this.a(this);
            }

            public void onError(Throwable th2) {
                CompletableMergeSubscriber.this.b(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        CompletableMergeSubscriber(d dVar, int i10, boolean z10) {
            this.downstream = dVar;
            this.maxConcurrency = i10;
            this.delayErrors = z10;
            lazySet(1);
        }

        /* access modifiers changed from: package-private */
        public void a(MergeInnerObserver mergeInnerObserver) {
            this.set.c(mergeInnerObserver);
            if (decrementAndGet() == 0) {
                Throwable th2 = (Throwable) this.error.get();
                if (th2 != null) {
                    this.downstream.onError(th2);
                } else {
                    this.downstream.onComplete();
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(MergeInnerObserver mergeInnerObserver, Throwable th2) {
            this.set.c(mergeInnerObserver);
            if (!this.delayErrors) {
                this.upstream.cancel();
                this.set.dispose();
                if (this.error.addThrowable(th2)) {
                    if (getAndSet(0) <= 0) {
                        return;
                    }
                }
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (this.error.addThrowable(th2)) {
                if (decrementAndGet() != 0) {
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1);
                        return;
                    }
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th2);
            return;
            this.downstream.onError(this.error.terminate());
        }

        /* renamed from: c */
        public void onNext(g gVar) {
            getAndIncrement();
            MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
            this.set.b(mergeInnerObserver);
            gVar.e(mergeInnerObserver);
        }

        public void dispose() {
            this.upstream.cancel();
            this.set.dispose();
        }

        public boolean isDisposed() {
            return this.set.isDisposed();
        }

        public void onComplete() {
            if (decrementAndGet() != 0) {
                return;
            }
            if (((Throwable) this.error.get()) != null) {
                this.downstream.onError(this.error.terminate());
            } else {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.delayErrors) {
                this.set.dispose();
                if (this.error.addThrowable(th2)) {
                    if (getAndSet(0) <= 0) {
                        return;
                    }
                }
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (this.error.addThrowable(th2)) {
                if (decrementAndGet() != 0) {
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th2);
            return;
            this.downstream.onError(this.error.terminate());
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                int i10 = this.maxConcurrency;
                qVar.request(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i10);
            }
        }
    }

    public CompletableMerge(o<? extends g> oVar, int i10, boolean z10) {
        this.f88078a = oVar;
        this.f88079b = i10;
        this.f88080c = z10;
    }

    public void M0(d dVar) {
        this.f88078a.subscribe(new CompletableMergeSubscriber(dVar, this.f88079b, this.f88080c));
    }
}
