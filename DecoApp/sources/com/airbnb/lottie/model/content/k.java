package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.r;
import com.airbnb.lottie.model.animatable.h;
import com.airbnb.lottie.model.layer.a;

public class k implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f17002a;

    /* renamed from: b  reason: collision with root package name */
    private final int f17003b;

    /* renamed from: c  reason: collision with root package name */
    private final h f17004c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f17005d;

    public k(String str, int i10, h hVar, boolean z10) {
        this.f17002a = str;
        this.f17003b = i10;
        this.f17004c = hVar;
        this.f17005d = z10;
    }

    public c a(LottieDrawable lottieDrawable, a aVar) {
        return new r(lottieDrawable, aVar, this);
    }

    public String b() {
        return this.f17002a;
    }

    public h c() {
        return this.f17004c;
    }

    public boolean d() {
        return this.f17005d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f17002a + ", index=" + this.f17003b + '}';
    }
}
