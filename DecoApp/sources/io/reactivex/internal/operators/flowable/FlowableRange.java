package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import org.reactivestreams.p;
import pl.a;

public final class FlowableRange extends j<Integer> {

    /* renamed from: b  reason: collision with root package name */
    final int f88402b;

    /* renamed from: c  reason: collision with root package name */
    final int f88403c;

    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final int end;
        int index;

        BaseRangeSubscription(int i10, int i11) {
            this.index = i10;
            this.end = i11;
        }

        /* access modifiers changed from: package-private */
        public abstract void a();

        @Nullable
        /* renamed from: b */
        public final Integer poll() {
            int i10 = this.index;
            if (i10 == this.end) {
                return null;
            }
            this.index = i10 + 1;
            return Integer.valueOf(i10);
        }

        public final void cancel() {
            this.cancelled = true;
        }

        public final void clear() {
            this.index = this.end;
        }

        /* access modifiers changed from: package-private */
        public abstract void d(long j10);

        public final boolean isEmpty() {
            return this.index == this.end;
        }

        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10) && b.a(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    d(j10);
                }
            }
        }

        public final int requestFusion(int i10) {
            return i10 & 1;
        }
    }

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final a<? super Integer> downstream;

        RangeConditionalSubscription(a<? super Integer> aVar, int i10, int i11) {
            super(i10, i11);
            this.downstream = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10 = this.end;
            a<? super Integer> aVar = this.downstream;
            int i11 = this.index;
            while (i11 != i10) {
                if (!this.cancelled) {
                    aVar.p(Integer.valueOf(i11));
                    i11++;
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                aVar.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(long j10) {
            int i10 = this.end;
            int i11 = this.index;
            a<? super Integer> aVar = this.downstream;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 != i10) {
                            j10 = get();
                            if (j11 == j10) {
                                this.index = i11;
                                j10 = addAndGet(-j11);
                            }
                        } else if (!this.cancelled) {
                            aVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        if (aVar.p(Integer.valueOf(i11))) {
                            j11++;
                        }
                        i11++;
                    } else {
                        return;
                    }
                }
            } while (j10 != 0);
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final p<? super Integer> downstream;

        RangeSubscription(p<? super Integer> pVar, int i10, int i11) {
            super(i10, i11);
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10 = this.end;
            p<? super Integer> pVar = this.downstream;
            int i11 = this.index;
            while (i11 != i10) {
                if (!this.cancelled) {
                    pVar.onNext(Integer.valueOf(i11));
                    i11++;
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                pVar.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(long j10) {
            int i10 = this.end;
            int i11 = this.index;
            p<? super Integer> pVar = this.downstream;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 != i10) {
                            j10 = get();
                            if (j11 == j10) {
                                this.index = i11;
                                j10 = addAndGet(-j11);
                            }
                        } else if (!this.cancelled) {
                            pVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        pVar.onNext(Integer.valueOf(i11));
                        j11++;
                        i11++;
                    } else {
                        return;
                    }
                }
            } while (j10 != 0);
        }
    }

    public FlowableRange(int i10, int i11) {
        this.f88402b = i10;
        this.f88403c = i10 + i11;
    }

    public void l6(p<? super Integer> pVar) {
        pVar.onSubscribe(pVar instanceof a ? new RangeConditionalSubscription((a) pVar, this.f88402b, this.f88403c) : new RangeSubscription(pVar, this.f88402b, this.f88403c));
    }
}
