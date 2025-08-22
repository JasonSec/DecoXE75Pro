package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.a;
import io.reactivex.i;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import ol.c;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableGenerate<T, S> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<S> f88281b;

    /* renamed from: c  reason: collision with root package name */
    final c<S, i<T>, S> f88282c;

    /* renamed from: d  reason: collision with root package name */
    final g<? super S> f88283d;

    static final class GeneratorSubscription<T, S> extends AtomicLong implements i<T>, q {
        private static final long serialVersionUID = 7565982551505011832L;
        volatile boolean cancelled;
        final g<? super S> disposeState;
        final p<? super T> downstream;
        final c<S, ? super i<T>, S> generator;
        boolean hasNext;
        S state;
        boolean terminate;

        GeneratorSubscription(p<? super T> pVar, c<S, ? super i<T>, S> cVar, g<? super S> gVar, S s10) {
            this.downstream = pVar;
            this.generator = cVar;
            this.disposeState = gVar;
            this.state = s10;
        }

        private void e(S s10) {
            try {
                this.disposeState.accept(s10);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (b.a(this, 1) == 0) {
                    S s10 = this.state;
                    this.state = null;
                    e(s10);
                }
            }
        }

        public void onComplete() {
            if (!this.terminate) {
                this.terminate = true;
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.terminate) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.terminate = true;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            Throwable nullPointerException;
            if (!this.terminate) {
                if (this.hasNext) {
                    nullPointerException = new IllegalStateException("onNext already called in this generate turn");
                } else if (t10 == null) {
                    nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                } else {
                    this.hasNext = true;
                    this.downstream.onNext(t10);
                    return;
                }
                onError(nullPointerException);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10) && b.a(this, j10) == 0) {
                S s10 = this.state;
                c<S, ? super i<T>, S> cVar = this.generator;
                loop0:
                do {
                    long j11 = 0;
                    while (true) {
                        if (j11 == j10) {
                            j10 = get();
                            if (j11 == j10) {
                                this.state = s10;
                                j10 = addAndGet(-j11);
                            }
                        } else if (this.cancelled) {
                            break loop0;
                        } else {
                            this.hasNext = false;
                            try {
                                s10 = cVar.apply(s10, this);
                                if (this.terminate) {
                                    this.cancelled = true;
                                    break loop0;
                                }
                                j11++;
                            } catch (Throwable th2) {
                                a.b(th2);
                                this.cancelled = true;
                                this.state = null;
                                onError(th2);
                            }
                        }
                    }
                    this.state = null;
                    e(s10);
                    return;
                } while (j10 != 0);
            }
        }
    }

    public FlowableGenerate(Callable<S> callable, c<S, i<T>, S> cVar, g<? super S> gVar) {
        this.f88281b = callable;
        this.f88282c = cVar;
        this.f88283d = gVar;
    }

    public void l6(p<? super T> pVar) {
        try {
            pVar.onSubscribe(new GeneratorSubscription(pVar, this.f88282c, this.f88283d, this.f88281b.call()));
        } catch (Throwable th2) {
            a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
