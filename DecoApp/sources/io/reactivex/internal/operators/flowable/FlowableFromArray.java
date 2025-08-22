package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import org.reactivestreams.p;
import pl.a;

public final class FlowableFromArray<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final T[] f88278b;

    static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        final a<? super T> downstream;

        ArrayConditionalSubscription(a<? super T> aVar, T[] tArr) {
            super(tArr);
            this.downstream = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            T[] tArr = this.array;
            int length = tArr.length;
            a<? super T> aVar = this.downstream;
            int i10 = this.index;
            while (i10 != length) {
                if (!this.cancelled) {
                    T t10 = tArr[i10];
                    if (t10 == null) {
                        aVar.onError(new NullPointerException("The element at index " + i10 + " is null"));
                        return;
                    }
                    aVar.p(t10);
                    i10++;
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                aVar.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void b(long j10) {
            T[] tArr = this.array;
            int length = tArr.length;
            int i10 = this.index;
            a<? super T> aVar = this.downstream;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 != length) {
                            j10 = get();
                            if (j11 == j10) {
                                this.index = i10;
                                j10 = addAndGet(-j11);
                            }
                        } else if (!this.cancelled) {
                            aVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        T t10 = tArr[i10];
                        if (t10 == null) {
                            aVar.onError(new NullPointerException("The element at index " + i10 + " is null"));
                            return;
                        }
                        if (aVar.p(t10)) {
                            j11++;
                        }
                        i10++;
                    } else {
                        return;
                    }
                }
            } while (j10 != 0);
        }
    }

    static final class ArraySubscription<T> extends BaseArraySubscription<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        final p<? super T> downstream;

        ArraySubscription(p<? super T> pVar, T[] tArr) {
            super(tArr);
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            T[] tArr = this.array;
            int length = tArr.length;
            p<? super T> pVar = this.downstream;
            int i10 = this.index;
            while (i10 != length) {
                if (!this.cancelled) {
                    T t10 = tArr[i10];
                    if (t10 == null) {
                        pVar.onError(new NullPointerException("The element at index " + i10 + " is null"));
                        return;
                    }
                    pVar.onNext(t10);
                    i10++;
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                pVar.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void b(long j10) {
            T[] tArr = this.array;
            int length = tArr.length;
            int i10 = this.index;
            p<? super T> pVar = this.downstream;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 != length) {
                            j10 = get();
                            if (j11 == j10) {
                                this.index = i10;
                                j10 = addAndGet(-j11);
                            }
                        } else if (!this.cancelled) {
                            pVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        T t10 = tArr[i10];
                        if (t10 == null) {
                            pVar.onError(new NullPointerException("The element at index " + i10 + " is null"));
                            return;
                        }
                        pVar.onNext(t10);
                        j11++;
                        i10++;
                    } else {
                        return;
                    }
                }
            } while (j10 != 0);
        }
    }

    static abstract class BaseArraySubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        final T[] array;
        volatile boolean cancelled;
        int index;

        BaseArraySubscription(T[] tArr) {
            this.array = tArr;
        }

        /* access modifiers changed from: package-private */
        public abstract void a();

        /* access modifiers changed from: package-private */
        public abstract void b(long j10);

        public final void cancel() {
            this.cancelled = true;
        }

        public final void clear() {
            this.index = this.array.length;
        }

        public final boolean isEmpty() {
            return this.index == this.array.length;
        }

        @Nullable
        public final T poll() {
            int i10 = this.index;
            T[] tArr = this.array;
            if (i10 == tArr.length) {
                return null;
            }
            this.index = i10 + 1;
            return io.reactivex.internal.functions.a.g(tArr[i10], "array element is null");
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

    public FlowableFromArray(T[] tArr) {
        this.f88278b = tArr;
    }

    public void l6(p<? super T> pVar) {
        pVar.onSubscribe(pVar instanceof a ? new ArrayConditionalSubscription((a) pVar, this.f88278b) : new ArraySubscription(pVar, this.f88278b));
    }
}
