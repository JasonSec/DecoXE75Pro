package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.c;
import com.airbnb.lottie.value.a;
import java.util.List;

public class d extends f<c> {

    /* renamed from: i  reason: collision with root package name */
    private final c f16748i;

    public d(List<a<c>> list) {
        super(list);
        int i10 = 0;
        c cVar = (c) list.get(0).f17229b;
        i10 = cVar != null ? cVar.c() : i10;
        this.f16748i = new c(new float[i10], new int[i10]);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: o */
    public c i(a<c> aVar, float f10) {
        this.f16748i.d((c) aVar.f17229b, (c) aVar.f17230c, f10);
        return this.f16748i;
    }
}
