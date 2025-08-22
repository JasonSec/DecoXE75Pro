package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.d;
import com.airbnb.lottie.model.layer.a;
import java.util.Arrays;
import java.util.List;

public class j implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16999a;

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f17000b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f17001c;

    public j(String str, List<b> list, boolean z10) {
        this.f16999a = str;
        this.f17000b = list;
        this.f17001c = z10;
    }

    public c a(LottieDrawable lottieDrawable, a aVar) {
        return new d(lottieDrawable, aVar, this);
    }

    public List<b> b() {
        return this.f17000b;
    }

    public String c() {
        return this.f16999a;
    }

    public boolean d() {
        return this.f17001c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f16999a + "' Shapes: " + Arrays.toString(this.f17000b.toArray()) + '}';
    }
}
