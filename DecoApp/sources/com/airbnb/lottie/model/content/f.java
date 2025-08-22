package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.p;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.model.layer.a;

public class f implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16980a;

    /* renamed from: b  reason: collision with root package name */
    private final m<PointF, PointF> f16981b;

    /* renamed from: c  reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.f f16982c;

    /* renamed from: d  reason: collision with root package name */
    private final b f16983d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f16984e;

    public f(String str, m<PointF, PointF> mVar, com.airbnb.lottie.model.animatable.f fVar, b bVar, boolean z10) {
        this.f16980a = str;
        this.f16981b = mVar;
        this.f16982c = fVar;
        this.f16983d = bVar;
        this.f16984e = z10;
    }

    public c a(LottieDrawable lottieDrawable, a aVar) {
        return new p(lottieDrawable, aVar, this);
    }

    public b b() {
        return this.f16983d;
    }

    public String c() {
        return this.f16980a;
    }

    public m<PointF, PointF> d() {
        return this.f16981b;
    }

    public com.airbnb.lottie.model.animatable.f e() {
        return this.f16982c;
    }

    public boolean f() {
        return this.f16984e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f16981b + ", size=" + this.f16982c + '}';
    }
}
