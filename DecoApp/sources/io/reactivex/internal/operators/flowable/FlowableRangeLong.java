package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import org.reactivestreams.p;
import pl.a;

public final class FlowableRangeLong extends j<Long> {

    /* renamed from: b  reason: collision with root package name */
    final long f88404b;

    /* renamed from: c  reason: collision with root package name */
    final long f88405c;

    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final long end;
        long index;

        BaseRangeSubscription(long j10, long j11) {
            this.index = j10;
            this.end = j11;
        }

        /* access modifiers changed from: package-private */
        public abstract void a();

        @Nullable
        /* renamed from: b */
        public final Long poll() {
            long j10 = this.index;
            if (j10 == this.end) {
                return null;
            }
            this.index = 1 + j10;
            return Long.valueOf(j10);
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
        final a<? super Long> downstream;

        RangeConditionalSubscription(a<? super Long> aVar, long j10, long j11) {
            super(j10, j11);
            this.downstream = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            long j10 = this.end;
            a<? super Long> aVar = this.downstream;
            long j11 = this.index;
            while (j11 != j10) {
                if (!this.cancelled) {
                    aVar.p(Long.valueOf(j11));
                    j11++;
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
            long j11 = this.end;
            long j12 = this.index;
            a<? super Long> aVar = this.downstream;
            do {
                long j13 = 0;
                while (true) {
                    if (j13 == j10 || j12 == j11) {
                        if (j12 != j11) {
                            j10 = get();
                            if (j13 == j10) {
                                this.index = j12;
                                j10 = addAndGet(-j13);
                            }
                        } else if (!this.cancelled) {
                            aVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        if (aVar.p(Long.valueOf(j12))) {
                            j13++;
                        }
                        j12++;
                    } else {
                        return;
                    }
                }
            } while (j10 != 0);
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final p<? super Long> downstream;

        RangeSubscription(p<? super Long> pVar, long j10, long j11) {
            super(j10, j11);
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            long j10 = this.end;
            p<? super Long> pVar = this.downstream;
            long j11 = this.index;
            while (j11 != j10) {
                if (!this.cancelled) {
                    pVar.onNext(Long.valueOf(j11));
                    j11++;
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
            long j11 = this.end;
            long j12 = this.index;
            p<? super Long> pVar = this.downstream;
            do {
                long j13 = 0;
                while (true) {
                    if (j13 == j10 || j12 == j11) {
                        if (j12 != j11) {
                            j10 = get();
                            if (j13 == j10) {
                                this.index = j12;
                                j10 = addAndGet(-j13);
                            }
                        } else if (!this.cancelled) {
                            pVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        pVar.onNext(Long.valueOf(j12));
                        j13++;
                        j12++;
                    } else {
                        return;
                    }
                }
            } while (j10 != 0);
        }
    }

    public FlowableRangeLong(long j10, long j11) {
        this.f88404b = j10;
        this.f88405c = j10 + j11;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [org.reactivestreams.q] */
    /* JADX WARNING: type inference failed for: r7v1, types: [io.reactivex.internal.operators.flowable.FlowableRangeLong$RangeSubscription] */
    /* JADX WARNING: type inference failed for: r1v1, types: [io.reactivex.internal.operators.flowable.FlowableRangeLong$RangeConditionalSubscription] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super java.lang.Long> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof pl.a
            if (r0 == 0) goto L_0x0012
            io.reactivex.internal.operators.flowable.FlowableRangeLong$RangeConditionalSubscription r0 = new io.reactivex.internal.operators.flowable.FlowableRangeLong$RangeConditionalSubscription
            r2 = r14
            pl.a r2 = (pl.a) r2
            long r3 = r13.f88404b
            long r5 = r13.f88405c
            r1 = r0
            r1.<init>(r2, r3, r5)
            goto L_0x001d
        L_0x0012:
            io.reactivex.internal.operators.flowable.FlowableRangeLong$RangeSubscription r0 = new io.reactivex.internal.operators.flowable.FlowableRangeLong$RangeSubscription
            long r9 = r13.f88404b
            long r11 = r13.f88405c
            r7 = r0
            r8 = r14
            r7.<init>(r8, r9, r11)
        L_0x001d:
            r14.onSubscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRangeLong.l6(org.reactivestreams.p):void");
    }
}
