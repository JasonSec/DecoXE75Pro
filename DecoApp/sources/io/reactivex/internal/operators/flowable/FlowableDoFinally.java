package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import ol.a;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableDoFinally<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final a f88252c;

    static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements pl.a<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final pl.a<? super T> downstream;
        final a onFinally;
        l<T> qs;
        boolean syncFused;
        q upstream;

        DoFinallyConditionalSubscriber(pl.a<? super T> aVar, a aVar2) {
            this.downstream = aVar;
            this.onFinally = aVar2;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void cancel() {
            this.upstream.cancel();
            b();
        }

        public void clear() {
            this.qs.clear();
        }

        public boolean isEmpty() {
            return this.qs.isEmpty();
        }

        public void onComplete() {
            this.downstream.onComplete();
            b();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            b();
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (qVar instanceof l) {
                    this.qs = (l) qVar;
                }
                this.downstream.onSubscribe(this);
            }
        }

        public boolean p(T t10) {
            return this.downstream.p(t10);
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.qs.poll();
            if (poll == null && this.syncFused) {
                b();
            }
            return poll;
        }

        public void request(long j10) {
            this.upstream.request(j10);
        }

        public int requestFusion(int i10) {
            l<T> lVar = this.qs;
            boolean z10 = false;
            if (lVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int requestFusion = lVar.requestFusion(i10);
            if (requestFusion != 0) {
                if (requestFusion == 1) {
                    z10 = true;
                }
                this.syncFused = z10;
            }
            return requestFusion;
        }
    }

    static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements o<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final p<? super T> downstream;
        final a onFinally;
        l<T> qs;
        boolean syncFused;
        q upstream;

        DoFinallySubscriber(p<? super T> pVar, a aVar) {
            this.downstream = pVar;
            this.onFinally = aVar;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void cancel() {
            this.upstream.cancel();
            b();
        }

        public void clear() {
            this.qs.clear();
        }

        public boolean isEmpty() {
            return this.qs.isEmpty();
        }

        public void onComplete() {
            this.downstream.onComplete();
            b();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            b();
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (qVar instanceof l) {
                    this.qs = (l) qVar;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.qs.poll();
            if (poll == null && this.syncFused) {
                b();
            }
            return poll;
        }

        public void request(long j10) {
            this.upstream.request(j10);
        }

        public int requestFusion(int i10) {
            l<T> lVar = this.qs;
            boolean z10 = false;
            if (lVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int requestFusion = lVar.requestFusion(i10);
            if (requestFusion != 0) {
                if (requestFusion == 1) {
                    z10 = true;
                }
                this.syncFused = z10;
            }
            return requestFusion;
        }
    }

    public FlowableDoFinally(j<T> jVar, a aVar) {
        super(jVar);
        this.f88252c = aVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        o oVar;
        j<T> jVar;
        if (pVar instanceof pl.a) {
            jVar = this.f88548b;
            oVar = new DoFinallyConditionalSubscriber((pl.a) pVar, this.f88252c);
        } else {
            jVar = this.f88548b;
            oVar = new DoFinallySubscriber(pVar, this.f88252c);
        }
        jVar.k6(oVar);
    }
}
