package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class m<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88764b;

    /* renamed from: c  reason: collision with root package name */
    final ol.o<? super T, ? extends o<? extends R>> f88765c;

    /* renamed from: d  reason: collision with root package name */
    final int f88766d;

    /* renamed from: e  reason: collision with root package name */
    final int f88767e;

    /* renamed from: f  reason: collision with root package name */
    final ErrorMode f88768f;

    public m(o<T> oVar, ol.o<? super T, ? extends o<? extends R>> oVar2, int i10, int i11, ErrorMode errorMode) {
        this.f88764b = oVar;
        this.f88765c = oVar2;
        this.f88766d = i10;
        this.f88767e = i11;
        this.f88768f = errorMode;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f88764b.subscribe(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(pVar, this.f88765c, this.f88766d, this.f88767e, this.f88768f));
    }
}
