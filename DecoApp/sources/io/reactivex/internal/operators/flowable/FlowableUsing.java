package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.g;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableUsing<T, D> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends D> f88517b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super D, ? extends org.reactivestreams.o<? extends T>> f88518c;

    /* renamed from: d  reason: collision with root package name */
    final g<? super D> f88519d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88520e;

    static final class UsingSubscriber<T, D> extends AtomicBoolean implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = 5904473792286235046L;
        final g<? super D> disposer;
        final p<? super T> downstream;
        final boolean eager;
        final D resource;
        q upstream;

        UsingSubscriber(p<? super T> pVar, D d10, g<? super D> gVar, boolean z10) {
            this.downstream = pVar;
            this.resource = d10;
            this.disposer = gVar;
            this.eager = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void cancel() {
            a();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    } catch (Throwable th2) {
                        a.b(th2);
                        this.downstream.onError(th2);
                        return;
                    }
                }
                this.upstream.cancel();
                this.downstream.onComplete();
                return;
            }
            this.downstream.onComplete();
            this.upstream.cancel();
            a();
        }

        public void onError(Throwable th2) {
            Throwable th3;
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    } catch (Throwable th4) {
                        th3 = th4;
                        a.b(th3);
                    }
                }
                th3 = null;
                this.upstream.cancel();
                if (th3 != null) {
                    this.downstream.onError(new CompositeException(th2, th3));
                    return;
                }
                this.downstream.onError(th2);
                return;
            }
            this.downstream.onError(th2);
            this.upstream.cancel();
            a();
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.upstream.request(j10);
        }
    }

    public FlowableUsing(Callable<? extends D> callable, o<? super D, ? extends org.reactivestreams.o<? extends T>> oVar, g<? super D> gVar, boolean z10) {
        this.f88517b = callable;
        this.f88518c = oVar;
        this.f88519d = gVar;
        this.f88520e = z10;
    }

    public void l6(p<? super T> pVar) {
        try {
            Object call = this.f88517b.call();
            try {
                ((org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88518c.apply(call), "The sourceSupplier returned a null Publisher")).subscribe(new UsingSubscriber(pVar, call, this.f88519d, this.f88520e));
            } catch (Throwable th2) {
                a.b(th2);
                EmptySubscription.error(new CompositeException(th, th2), pVar);
            }
        } catch (Throwable th3) {
            a.b(th3);
            EmptySubscription.error(th3, pVar);
        }
    }
}
