package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class j0<T> extends a<T, T> {

    static final class a<T> implements o<T>, l<T> {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88666a;

        /* renamed from: b  reason: collision with root package name */
        q f88667b;

        a(p<? super T> pVar) {
            this.f88666a = pVar;
        }

        public void cancel() {
            this.f88667b.cancel();
        }

        public void clear() {
        }

        public boolean isEmpty() {
            return true;
        }

        public boolean offer(T t10) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        public boolean offer(T t10, T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        public void onComplete() {
            this.f88666a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88666a.onError(th2);
        }

        public void onNext(T t10) {
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88667b, qVar)) {
                this.f88667b = qVar;
                this.f88666a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        @Nullable
        public T poll() {
            return null;
        }

        public void request(long j10) {
        }

        public int requestFusion(int i10) {
            return i10 & 2;
        }
    }

    public j0(j<T> jVar) {
        super(jVar);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar));
    }
}
