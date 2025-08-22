package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.Iterator;
import org.reactivestreams.p;

public final class FlowableFromIterable<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Iterable<? extends T> f88279b;

    static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;

        /* renamed from: it  reason: collision with root package name */
        Iterator<? extends T> f88280it;
        boolean once;

        BaseRangeSubscription(Iterator<? extends T> it2) {
            this.f88280it = it2;
        }

        /* access modifiers changed from: package-private */
        public abstract void a();

        /* access modifiers changed from: package-private */
        public abstract void b(long j10);

        public final void cancel() {
            this.cancelled = true;
        }

        public final void clear() {
            this.f88280it = null;
        }

        public final boolean isEmpty() {
            Iterator<? extends T> it2 = this.f88280it;
            return it2 == null || !it2.hasNext();
        }

        @Nullable
        public final T poll() {
            Iterator<? extends T> it2 = this.f88280it;
            if (it2 == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            } else if (!it2.hasNext()) {
                return null;
            }
            return a.g(this.f88280it.next(), "Iterator.next() returned a null value");
        }

        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10) && b.a(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j10);
                }
            }
        }

        public final int requestFusion(int i10) {
            return i10 & 1;
        }
    }

    static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final pl.a<? super T> downstream;

        IteratorConditionalSubscription(pl.a<? super T> aVar, Iterator<? extends T> it2) {
            super(it2);
            this.downstream = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            Iterator<? extends T> it2 = this.f88280it;
            pl.a<? super T> aVar = this.downstream;
            while (!this.cancelled) {
                try {
                    Object next = it2.next();
                    if (!this.cancelled) {
                        if (next == null) {
                            th = new NullPointerException("Iterator.next() returned a null value");
                            aVar.onError(th);
                            return;
                        }
                        aVar.p(next);
                        if (!this.cancelled) {
                            if (!it2.hasNext()) {
                                if (!this.cancelled) {
                                    aVar.onComplete();
                                    return;
                                }
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    io.reactivex.exceptions.a.b(th);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(long j10) {
            Iterator<? extends T> it2 = this.f88280it;
            pl.a<? super T> aVar = this.downstream;
            loop0:
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            j10 = addAndGet(-j11);
                        }
                    } else if (!this.cancelled) {
                        try {
                            Object next = it2.next();
                            if (!this.cancelled) {
                                if (next == null) {
                                    th = new NullPointerException("Iterator.next() returned a null value");
                                    break loop0;
                                }
                                boolean p10 = aVar.p(next);
                                if (!this.cancelled) {
                                    if (!it2.hasNext()) {
                                        if (!this.cancelled) {
                                            aVar.onComplete();
                                            return;
                                        }
                                        return;
                                    } else if (p10) {
                                        j11++;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            io.reactivex.exceptions.a.b(th);
                        }
                    } else {
                        return;
                    }
                }
                aVar.onError(th);
                return;
            } while (j10 != 0);
        }
    }

    static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final p<? super T> downstream;

        IteratorSubscription(p<? super T> pVar, Iterator<? extends T> it2) {
            super(it2);
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            Iterator<? extends T> it2 = this.f88280it;
            p<? super T> pVar = this.downstream;
            while (!this.cancelled) {
                try {
                    Object next = it2.next();
                    if (!this.cancelled) {
                        if (next == null) {
                            th = new NullPointerException("Iterator.next() returned a null value");
                            pVar.onError(th);
                            return;
                        }
                        pVar.onNext(next);
                        if (!this.cancelled) {
                            if (!it2.hasNext()) {
                                if (!this.cancelled) {
                                    pVar.onComplete();
                                    return;
                                }
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    io.reactivex.exceptions.a.b(th);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(long j10) {
            Iterator<? extends T> it2 = this.f88280it;
            p<? super T> pVar = this.downstream;
            loop0:
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            j10 = addAndGet(-j11);
                        }
                    } else if (!this.cancelled) {
                        try {
                            Object next = it2.next();
                            if (!this.cancelled) {
                                if (next == null) {
                                    th = new NullPointerException("Iterator.next() returned a null value");
                                    break loop0;
                                }
                                pVar.onNext(next);
                                if (!this.cancelled) {
                                    if (it2.hasNext()) {
                                        j11++;
                                    } else if (!this.cancelled) {
                                        pVar.onComplete();
                                        return;
                                    } else {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            io.reactivex.exceptions.a.b(th);
                        }
                    } else {
                        return;
                    }
                }
                pVar.onError(th);
                return;
            } while (j10 != 0);
        }
    }

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.f88279b = iterable;
    }

    public static <T> void N8(p<? super T> pVar, Iterator<? extends T> it2) {
        try {
            if (!it2.hasNext()) {
                EmptySubscription.complete(pVar);
            } else {
                pVar.onSubscribe(pVar instanceof pl.a ? new IteratorConditionalSubscription((pl.a) pVar, it2) : new IteratorSubscription(pVar, it2));
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }

    public void l6(p<? super T> pVar) {
        try {
            N8(pVar, this.f88279b.iterator());
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
