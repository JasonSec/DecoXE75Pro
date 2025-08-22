package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.g;
import io.reactivex.j;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableWithLatestFromMany<T, R> extends a<T, R> {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final o<?>[] f88539c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final Iterable<? extends o<?>> f88540d;

    /* renamed from: e  reason: collision with root package name */
    final ol.o<? super Object[], R> f88541e;

    static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements pl.a<T>, q {
        private static final long serialVersionUID = 1577321883966341961L;
        final ol.o<? super Object[], R> combiner;
        volatile boolean done;
        final p<? super R> downstream;
        final AtomicThrowable error;
        final AtomicLong requested;
        final WithLatestInnerSubscriber[] subscribers;
        final AtomicReference<q> upstream;
        final AtomicReferenceArray<Object> values;

        WithLatestFromSubscriber(p<? super R> pVar, ol.o<? super Object[], R> oVar, int i10) {
            this.downstream = pVar;
            this.combiner = oVar;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = new WithLatestInnerSubscriber[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                withLatestInnerSubscriberArr[i11] = new WithLatestInnerSubscriber(this, i11);
            }
            this.subscribers = withLatestInnerSubscriberArr;
            this.values = new AtomicReferenceArray<>(i10);
            this.upstream = new AtomicReference<>();
            this.requested = new AtomicLong();
            this.error = new AtomicThrowable();
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.subscribers;
            for (int i11 = 0; i11 < withLatestInnerSubscriberArr.length; i11++) {
                if (i11 != i10) {
                    withLatestInnerSubscriberArr[i11].a();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, boolean z10) {
            if (!z10) {
                this.done = true;
                SubscriptionHelper.cancel(this.upstream);
                a(i10);
                g.b(this.downstream, this, this.error);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, Throwable th2) {
            this.done = true;
            SubscriptionHelper.cancel(this.upstream);
            a(i10);
            g.d(this.downstream, th2, this, this.error);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            for (WithLatestInnerSubscriber a10 : this.subscribers) {
                a10.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(int i10, Object obj) {
            this.values.set(i10, obj);
        }

        /* access modifiers changed from: package-private */
        public void e(o<?>[] oVarArr, int i10) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.subscribers;
            AtomicReference<q> atomicReference = this.upstream;
            for (int i11 = 0; i11 < i10 && atomicReference.get() != SubscriptionHelper.CANCELLED; i11++) {
                oVarArr[i11].subscribe(withLatestInnerSubscriberArr[i11]);
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                a(-1);
                g.b(this.downstream, this, this.error);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            a(-1);
            g.d(this.downstream, th2, this, this.error);
        }

        public void onNext(T t10) {
            if (!p(t10) && !this.done) {
                this.upstream.get().request(1);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, qVar);
        }

        public boolean p(T t10) {
            if (this.done) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.values;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[(length + 1)];
            objArr[0] = t10;
            int i10 = 0;
            while (i10 < length) {
                Object obj = atomicReferenceArray.get(i10);
                if (obj == null) {
                    return false;
                }
                i10++;
                objArr[i10] = obj;
            }
            try {
                g.f(this.downstream, io.reactivex.internal.functions.a.g(this.combiner.apply(objArr), "The combiner returned a null value"), this, this.error);
                return true;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                onError(th2);
                return false;
            }
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j10);
        }
    }

    static final class WithLatestInnerSubscriber extends AtomicReference<q> implements io.reactivex.o<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        boolean hasValue;
        final int index;
        final WithLatestFromSubscriber<?, ?> parent;

        WithLatestInnerSubscriber(WithLatestFromSubscriber<?, ?> withLatestFromSubscriber, int i10) {
            this.parent = withLatestFromSubscriber;
            this.index = i10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            this.parent.b(this.index, this.hasValue);
        }

        public void onError(Throwable th2) {
            this.parent.c(this.index, th2);
        }

        public void onNext(Object obj) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.d(this.index, obj);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    final class a implements ol.o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return io.reactivex.internal.functions.a.g(FlowableWithLatestFromMany.this.f88541e.apply(new Object[]{t10}), "The combiner returned a null value");
        }
    }

    public FlowableWithLatestFromMany(@NonNull j<T> jVar, @NonNull Iterable<? extends o<?>> iterable, @NonNull ol.o<? super Object[], R> oVar) {
        super(jVar);
        this.f88539c = null;
        this.f88540d = iterable;
        this.f88541e = oVar;
    }

    public FlowableWithLatestFromMany(@NonNull j<T> jVar, @NonNull o<?>[] oVarArr, ol.o<? super Object[], R> oVar) {
        super(jVar);
        this.f88539c = oVarArr;
        this.f88540d = null;
        this.f88541e = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        int i10;
        o<?>[] oVarArr = this.f88539c;
        if (oVarArr == null) {
            oVarArr = new o[8];
            try {
                i10 = 0;
                for (o<?> oVar : this.f88540d) {
                    if (i10 == oVarArr.length) {
                        oVarArr = (o[]) Arrays.copyOf(oVarArr, (i10 >> 1) + i10);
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
            new p0(this.f88548b, new a()).l6(pVar);
            return;
        }
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(pVar, this.f88541e, i10);
        pVar.onSubscribe(withLatestFromSubscriber);
        withLatestFromSubscriber.e(oVarArr, i10);
        this.f88548b.k6(withLatestFromSubscriber);
    }
}
