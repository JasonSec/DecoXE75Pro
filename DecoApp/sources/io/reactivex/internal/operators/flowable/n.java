package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.ErrorMode;
import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class n<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88773b;

    /* renamed from: c  reason: collision with root package name */
    final ol.o<? super T, ? extends o<? extends R>> f88774c;

    /* renamed from: d  reason: collision with root package name */
    final int f88775d;

    /* renamed from: e  reason: collision with root package name */
    final ErrorMode f88776e;

    public n(o<T> oVar, ol.o<? super T, ? extends o<? extends R>> oVar2, int i10, ErrorMode errorMode) {
        this.f88773b = oVar;
        this.f88774c = oVar2;
        this.f88775d = i10;
        this.f88776e = errorMode;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        if (!w0.b(this.f88773b, pVar, this.f88774c)) {
            this.f88773b.subscribe(FlowableConcatMap.N8(pVar, this.f88774c, this.f88775d, this.f88776e));
        }
    }
}
