package io.reactivex.internal.operators.parallel;

import io.reactivex.parallel.a;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class f<T> extends a<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<T>[] f89951a;

    public f(o<T>[] oVarArr) {
        this.f89951a = oVarArr;
    }

    public int F() {
        return this.f89951a.length;
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.f89951a[i10].subscribe(pVarArr[i10]);
            }
        }
    }
}
