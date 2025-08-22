package io.reactivex.internal.operators.flowable;

import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class d0<T, U> extends j<U> {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88589b;

    /* renamed from: c  reason: collision with root package name */
    final ol.o<? super T, ? extends o<? extends U>> f88590c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88591d;

    /* renamed from: e  reason: collision with root package name */
    final int f88592e;

    /* renamed from: f  reason: collision with root package name */
    final int f88593f;

    public d0(o<T> oVar, ol.o<? super T, ? extends o<? extends U>> oVar2, boolean z10, int i10, int i11) {
        this.f88589b = oVar;
        this.f88590c = oVar2;
        this.f88591d = z10;
        this.f88592e = i10;
        this.f88593f = i11;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        if (!w0.b(this.f88589b, pVar, this.f88590c)) {
            this.f88589b.subscribe(FlowableFlatMap.N8(pVar, this.f88590c, this.f88591d, this.f88592e, this.f88593f));
        }
    }
}
