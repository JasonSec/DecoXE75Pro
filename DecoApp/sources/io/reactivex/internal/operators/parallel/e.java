package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.parallel.a;
import ol.o;
import org.reactivestreams.p;

public final class e<T, R> extends a<R> {

    /* renamed from: a  reason: collision with root package name */
    final a<T> f89946a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f89947b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89948c;

    /* renamed from: d  reason: collision with root package name */
    final int f89949d;

    /* renamed from: e  reason: collision with root package name */
    final int f89950e;

    public e(a<T> aVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, boolean z10, int i10, int i11) {
        this.f89946a = aVar;
        this.f89947b = oVar;
        this.f89948c = z10;
        this.f89949d = i10;
        this.f89950e = i11;
    }

    public int F() {
        return this.f89946a.F();
    }

    public void Q(p<? super R>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pVarArr2[i10] = FlowableFlatMap.N8(pVarArr[i10], this.f89947b, this.f89948c, this.f89949d, this.f89950e);
            }
            this.f89946a.Q(pVarArr2);
        }
    }
}
