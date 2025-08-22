package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import io.reactivex.t;
import io.reactivex.w;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class MaybeConcatIterable<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Iterable<? extends w<? extends T>> f88908b;

    static final class ConcatMaybeObserver<T> extends AtomicInteger implements t<T>, q {
        private static final long serialVersionUID = 3520831347801429610L;
        final AtomicReference<Object> current = new AtomicReference<>(NotificationLite.COMPLETE);
        final SequentialDisposable disposables = new SequentialDisposable();
        final p<? super T> downstream;
        long produced;
        final AtomicLong requested = new AtomicLong();
        final Iterator<? extends w<? extends T>> sources;

        ConcatMaybeObserver(p<? super T> pVar, Iterator<? extends w<? extends T>> it2) {
            this.downstream = pVar;
            this.sources = it2;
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
                            try {
                                if (this.sources.hasNext()) {
                                    ((w) a.g(this.sources.next(), "The source Iterator returned a null MaybeSource")).a(this);
                                } else {
                                    pVar.onComplete();
                                }
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                pVar.onError(th2);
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
            this.downstream.onError(th2);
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

    public MaybeConcatIterable(Iterable<? extends w<? extends T>> iterable) {
        this.f88908b = iterable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        try {
            ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(pVar, (Iterator) a.g(this.f88908b.iterator(), "The sources Iterable returned a null Iterator"));
            pVar.onSubscribe(concatMaybeObserver);
            concatMaybeObserver.a();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
