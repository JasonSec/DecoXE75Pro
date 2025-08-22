package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableConcatArray<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T>[] f88225b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f88226c;

    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements io.reactivex.o<T> {
        private static final long serialVersionUID = -8158322871608889516L;
        final boolean delayError;
        final p<? super T> downstream;
        List<Throwable> errors;
        int index;
        long produced;
        final o<? extends T>[] sources;
        final AtomicInteger wip = new AtomicInteger();

        ConcatArraySubscriber(o<? extends T>[] oVarArr, boolean z10, p<? super T> pVar) {
            super(false);
            this.downstream = pVar;
            this.sources = oVarArr;
            this.delayError = z10;
        }

        public void onComplete() {
            if (this.wip.getAndIncrement() == 0) {
                o<? extends T>[] oVarArr = this.sources;
                int length = oVarArr.length;
                int i10 = this.index;
                while (i10 != length) {
                    o<? extends T> oVar = oVarArr[i10];
                    if (oVar == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (this.delayError) {
                            List list = this.errors;
                            if (list == null) {
                                list = new ArrayList((length - i10) + 1);
                                this.errors = list;
                            }
                            list.add(nullPointerException);
                            i10++;
                        } else {
                            this.downstream.onError(nullPointerException);
                            return;
                        }
                    } else {
                        long j10 = this.produced;
                        if (j10 != 0) {
                            this.produced = 0;
                            produced(j10);
                        }
                        oVar.subscribe(this);
                        i10++;
                        this.index = i10;
                        if (this.wip.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list2 = this.errors;
                if (list2 == null) {
                    this.downstream.onComplete();
                } else if (list2.size() == 1) {
                    this.downstream.onError(list2.get(0));
                } else {
                    this.downstream.onError(new CompositeException((Iterable<? extends Throwable>) list2));
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.delayError) {
                List list = this.errors;
                if (list == null) {
                    list = new ArrayList((this.sources.length - this.index) + 1);
                    this.errors = list;
                }
                list.add(th2);
                onComplete();
                return;
            }
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.produced++;
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            setSubscription(qVar);
        }
    }

    public FlowableConcatArray(o<? extends T>[] oVarArr, boolean z10) {
        this.f88225b = oVarArr;
        this.f88226c = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.f88225b, this.f88226c, pVar);
        pVar.onSubscribe(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }
}
