package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.j;
import io.reactivex.plugins.a;
import io.reactivex.y;
import org.reactivestreams.p;

public final class FlowableMaterialize<T> extends a<T, y<T>> {

    static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, y<T>> {
        private static final long serialVersionUID = -3740826063558713822L;

        MaterializeSubscriber(p<? super y<T>> pVar) {
            super(pVar);
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onDrop(y<T> yVar) {
            if (yVar.g()) {
                a.Y(yVar.d());
            }
        }

        public void onComplete() {
            complete(y.a());
        }

        public void onError(Throwable th2) {
            complete(y.b(th2));
        }

        public void onNext(T t10) {
            this.produced++;
            this.downstream.onNext(y.c(t10));
        }
    }

    public FlowableMaterialize(j<T> jVar) {
        super(jVar);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super y<T>> pVar) {
        this.f88548b.k6(new MaterializeSubscriber(pVar));
    }
}
