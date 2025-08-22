package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.model.content.h;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.a;
import java.util.List;

public class l extends a<h, Path> {

    /* renamed from: i  reason: collision with root package name */
    private final h f16760i = new h();

    /* renamed from: j  reason: collision with root package name */
    private final Path f16761j = new Path();

    public l(List<a<h>> list) {
        super(list);
    }

    /* renamed from: o */
    public Path i(a<h> aVar, float f10) {
        this.f16760i.c((h) aVar.f17229b, (h) aVar.f17230c, f10);
        i.h(this.f16760i, this.f16761j);
        return this.f16761j;
    }
}
