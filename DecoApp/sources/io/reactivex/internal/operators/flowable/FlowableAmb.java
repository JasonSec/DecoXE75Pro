package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableAmb<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T>[] f88184b;

    /* renamed from: c  reason: collision with root package name */
    final Iterable<? extends o<? extends T>> f88185c;

    static final class AmbInnerSubscriber<T> extends AtomicReference<q> implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = -1185974347409665484L;
        final p<? super T> downstream;
        final int index;
        final AtomicLong missedRequested = new AtomicLong();
        final a<T> parent;
        boolean won;

        AmbInnerSubscriber(a<T> aVar, int i10, p<? super T> pVar) {
            this.parent = aVar;
            this.index = i10;
            this.downstream = pVar;
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            if (!this.won) {
                if (this.parent.b(this.index)) {
                    this.won = true;
                } else {
                    ((q) get()).cancel();
                    return;
                }
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            if (!this.won) {
                if (this.parent.b(this.index)) {
                    this.won = true;
                } else {
                    ((q) get()).cancel();
                    io.reactivex.plugins.a.Y(th2);
                    return;
                }
            }
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.won) {
                if (this.parent.b(this.index)) {
                    this.won = true;
                } else {
                    ((q) get()).cancel();
                    return;
                }
            }
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, qVar);
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, j10);
        }
    }

    static final class a<T> implements q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88186a;

        /* renamed from: b  reason: collision with root package name */
        final AmbInnerSubscriber<T>[] f88187b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicInteger f88188c = new AtomicInteger();

        a(p<? super T> pVar, int i10) {
            this.f88186a = pVar;
            this.f88187b = new AmbInnerSubscriber[i10];
        }

        public void a(o<? extends T>[] oVarArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f88187b;
            int length = ambInnerSubscriberArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                ambInnerSubscriberArr[i10] = new AmbInnerSubscriber<>(this, i11, this.f88186a);
                i10 = i11;
            }
            this.f88188c.lazySet(0);
            this.f88186a.onSubscribe(this);
            for (int i12 = 0; i12 < length && this.f88188c.get() == 0; i12++) {
                oVarArr[i12].subscribe(ambInnerSubscriberArr[i12]);
            }
        }

        public boolean b(int i10) {
            int i11 = 0;
            if (this.f88188c.get() != 0 || !this.f88188c.compareAndSet(0, i10)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f88187b;
            int length = ambInnerSubscriberArr.length;
            while (i11 < length) {
                int i12 = i11 + 1;
                if (i12 != i10) {
                    ambInnerSubscriberArr[i11].cancel();
                }
                i11 = i12;
            }
            return true;
        }

        public void cancel() {
            if (this.f88188c.get() != -1) {
                this.f88188c.lazySet(-1);
                for (AmbInnerSubscriber<T> cancel : this.f88187b) {
                    cancel.cancel();
                }
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                int i10 = this.f88188c.get();
                if (i10 > 0) {
                    this.f88187b[i10 - 1].request(j10);
                } else if (i10 == 0) {
                    for (AmbInnerSubscriber<T> request : this.f88187b) {
                        request.request(j10);
                    }
                }
            }
        }
    }

    public FlowableAmb(o<? extends T>[] oVarArr, Iterable<? extends o<? extends T>> iterable) {
        this.f88184b = oVarArr;
        this.f88185c = iterable;
    }

    public void l6(p<? super T> pVar) {
        int i10;
        o<? extends T>[] oVarArr = this.f88184b;
        if (oVarArr == null) {
            oVarArr = new o[8];
            try {
                i10 = 0;
                for (o<? extends T> oVar : this.f88185c) {
                    if (oVar == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), pVar);
                        return;
                    }
                    if (i10 == oVarArr.length) {
                        o<? extends T>[] oVarArr2 = new o[((i10 >> 2) + i10)];
                        System.arraycopy(oVarArr, 0, oVarArr2, 0, i10);
                        oVarArr = oVarArr2;
                    }
                    int i11 = i10 + 1;
                    oVarArr[i10] = oVar;
                    i10 = i11;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptySubscription.error(th2, pVar);
                return;
            }
        } else {
            i10 = oVarArr.length;
        }
        if (i10 == 0) {
            EmptySubscription.complete(pVar);
        } else if (i10 == 1) {
            oVarArr[0].subscribe(pVar);
        } else {
            new a(pVar, i10).a(oVarArr);
        }
    }
}
