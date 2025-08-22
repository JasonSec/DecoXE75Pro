package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.t;
import io.reactivex.w;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import ol.o;
import org.reactivestreams.p;

public final class MaybeFlatMapIterableFlowable<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final w<T> f88935b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends Iterable<? extends R>> f88936c;

    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements t<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        volatile boolean cancelled;
        final p<? super R> downstream;

        /* renamed from: it  reason: collision with root package name */
        volatile Iterator<? extends R> f88937it;
        final o<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;
        final AtomicLong requested = new AtomicLong();
        b upstream;

        FlatMapIterableObserver(p<? super R> pVar, o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.downstream = pVar;
            this.mapper = oVar;
        }

        /* access modifiers changed from: package-private */
        public void b(p<? super R> pVar, Iterator<? extends R> it2) {
            while (!this.cancelled) {
                try {
                    pVar.onNext(it2.next());
                    if (!this.cancelled) {
                        if (!it2.hasNext()) {
                            pVar.onComplete();
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    a.b(th2);
                    pVar.onError(th2);
                    return;
                }
            }
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        public void clear() {
            this.f88937it = null;
        }

        /* access modifiers changed from: package-private */
        public void drain() {
            if (getAndIncrement() == 0) {
                p<? super R> pVar = this.downstream;
                Iterator<? extends R> it2 = this.f88937it;
                if (!this.outputFused || it2 == null) {
                    int i10 = 1;
                    while (true) {
                        if (it2 != null) {
                            long j10 = this.requested.get();
                            if (j10 == Long.MAX_VALUE) {
                                b(pVar, it2);
                                return;
                            }
                            long j11 = 0;
                            while (j11 != j10) {
                                if (!this.cancelled) {
                                    try {
                                        pVar.onNext(io.reactivex.internal.functions.a.g(it2.next(), "The iterator returned a null value"));
                                        if (!this.cancelled) {
                                            j11++;
                                            try {
                                                if (!it2.hasNext()) {
                                                    pVar.onComplete();
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                a.b(th2);
                                                pVar.onError(th2);
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        a.b(th3);
                                        pVar.onError(th3);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (j11 != 0) {
                                io.reactivex.internal.util.b.e(this.requested, j11);
                            }
                        }
                        i10 = addAndGet(-i10);
                        if (i10 != 0) {
                            if (it2 == null) {
                                it2 = this.f88937it;
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    pVar.onNext(null);
                    pVar.onComplete();
                }
            }
        }

        public boolean isEmpty() {
            return this.f88937it == null;
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                Iterator<? extends R> it2 = ((Iterable) this.mapper.apply(t10)).iterator();
                if (!it2.hasNext()) {
                    this.downstream.onComplete();
                    return;
                }
                this.f88937it = it2;
                drain();
            } catch (Throwable th2) {
                a.b(th2);
                this.downstream.onError(th2);
            }
        }

        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f88937it;
            if (it2 == null) {
                return null;
            }
            R g10 = io.reactivex.internal.functions.a.g(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f88937it = null;
            }
            return g10;
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this.requested, j10);
                drain();
            }
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public MaybeFlatMapIterableFlowable(w<T> wVar, o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f88935b = wVar;
        this.f88936c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f88935b.a(new FlatMapIterableObserver(pVar, this.f88936c));
    }
}
