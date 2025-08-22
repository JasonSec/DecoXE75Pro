package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.util.ErrorMode;
import ol.o;
import org.reactivestreams.p;

public final class a<T, R> extends io.reactivex.parallel.a<R> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89911a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f89912b;

    /* renamed from: c  reason: collision with root package name */
    final int f89913c;

    /* renamed from: d  reason: collision with root package name */
    final ErrorMode f89914d;

    public a(io.reactivex.parallel.a<T> aVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, ErrorMode errorMode) {
        this.f89911a = aVar;
        this.f89912b = (o) io.reactivex.internal.functions.a.g(oVar, "mapper");
        this.f89913c = i10;
        this.f89914d = (ErrorMode) io.reactivex.internal.functions.a.g(errorMode, "errorMode");
    }

    public int F() {
        return this.f89911a.F();
    }

    public void Q(p<? super R>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pVarArr2[i10] = FlowableConcatMap.N8(pVarArr[i10], this.f89912b, this.f89913c, this.f89914d);
            }
            this.f89911a.Q(pVarArr2);
        }
    }
}
