package io.reactivex.internal.operators.flowable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableMergeWithCompletable<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final g f88347c;

    static final class MergeWithSubscriber<T> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = -4592979584110982903L;
        final p<? super T> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        volatile boolean mainDone;
        final AtomicReference<q> mainSubscription = new AtomicReference<>();
        volatile boolean otherDone;
        final OtherObserver otherObserver = new OtherObserver(this);
        final AtomicLong requested = new AtomicLong();

        static final class OtherObserver extends AtomicReference<b> implements d {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithSubscriber<?> parent;

            OtherObserver(MergeWithSubscriber<?> mergeWithSubscriber) {
                this.parent = mergeWithSubscriber;
            }

            public void onComplete() {
                this.parent.a();
            }

            public void onError(Throwable th2) {
                this.parent.b(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        MergeWithSubscriber(p<? super T> pVar) {
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.otherDone = true;
            if (this.mainDone) {
                io.reactivex.internal.util.g.b(this.downstream, this, this.error);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(Throwable th2) {
            SubscriptionHelper.cancel(this.mainSubscription);
            io.reactivex.internal.util.g.d(this.downstream, th2, this, this.error);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
        }

        public void onComplete() {
            this.mainDone = true;
            if (this.otherDone) {
                io.reactivex.internal.util.g.b(this.downstream, this, this.error);
            }
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.otherObserver);
            io.reactivex.internal.util.g.d(this.downstream, th2, this, this.error);
        }

        public void onNext(T t10) {
            io.reactivex.internal.util.g.f(this.downstream, t10, this, this.error);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, qVar);
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, j10);
        }
    }

    public FlowableMergeWithCompletable(j<T> jVar, g gVar) {
        super(jVar);
        this.f88347c = gVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        MergeWithSubscriber mergeWithSubscriber = new MergeWithSubscriber(pVar);
        pVar.onSubscribe(mergeWithSubscriber);
        this.f88548b.k6(mergeWithSubscriber);
        this.f88347c.e(mergeWithSubscriber.otherObserver);
    }
}
