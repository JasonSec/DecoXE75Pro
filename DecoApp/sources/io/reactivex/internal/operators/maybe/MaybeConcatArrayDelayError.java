package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import io.reactivex.plugins.a;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class MaybeConcatArrayDelayError<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final w<? extends T>[] f88907b;

    static final class ConcatMaybeObserver<T> extends AtomicInteger implements t<T>, q {
        private static final long serialVersionUID = 3520831347801429610L;
        final AtomicReference<Object> current = new AtomicReference<>(NotificationLite.COMPLETE);
        final SequentialDisposable disposables = new SequentialDisposable();
        final p<? super T> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        int index;
        long produced;
        final AtomicLong requested = new AtomicLong();
        final w<? extends T>[] sources;

        ConcatMaybeObserver(p<? super T> pVar, w<? extends T>[] wVarArr) {
            this.downstream = pVar;
            this.sources = wVarArr;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                AtomicReference<Object> atomicReference = this.current;
                p<? super T> pVar = this.downstream;
                SequentialDisposable sequentialDisposable = this.disposables;
                while (!sequentialDisposable.isDisposed()) {
                    Object obj = atomicReference.get();
                    if (obj != null) {
                        boolean z10 = true;
                        if (obj != NotificationLite.COMPLETE) {
                            long j10 = this.produced;
                            if (j10 != this.requested.get()) {
                                this.produced = j10 + 1;
                                atomicReference.lazySet((Object) null);
                                pVar.onNext(obj);
                            } else {
                                z10 = false;
                            }
                        } else {
                            atomicReference.lazySet((Object) null);
                        }
                        if (z10 && !sequentialDisposable.isDisposed()) {
                            int i10 = this.index;
                            w<? extends T>[] wVarArr = this.sources;
                            if (i10 != wVarArr.length) {
                                this.index = i10 + 1;
                                wVarArr[i10].a(this);
                            } else if (((Throwable) this.errors.get()) != null) {
                                pVar.onError(this.errors.terminate());
                                return;
                            } else {
                                pVar.onComplete();
                                return;
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                atomicReference.lazySet((Object) null);
            }
        }

        public void cancel() {
            this.disposables.dispose();
        }

        public void onComplete() {
            this.current.lazySet(NotificationLite.COMPLETE);
            a();
        }

        public void onError(Throwable th2) {
            this.current.lazySet(NotificationLite.COMPLETE);
            if (this.errors.addThrowable(th2)) {
                a();
            } else {
                a.Y(th2);
            }
        }

        public void onSubscribe(b bVar) {
            this.disposables.replace(bVar);
        }

        public void onSuccess(T t10) {
            this.current.lazySet(t10);
            a();
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this.requested, j10);
                a();
            }
        }
    }

    public MaybeConcatArrayDelayError(w<? extends T>[] wVarArr) {
        this.f88907b = wVarArr;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(pVar, this.f88907b);
        pVar.onSubscribe(concatMaybeObserver);
        concatMaybeObserver.a();
    }
}
