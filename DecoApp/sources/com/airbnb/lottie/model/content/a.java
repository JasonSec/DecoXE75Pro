package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.model.animatable.f;
import com.airbnb.lottie.model.animatable.m;

public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16950a;

    /* renamed from: b  reason: collision with root package name */
    private final m<PointF, PointF> f16951b;

    /* renamed from: c  reason: collision with root package name */
    private final f f16952c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f16953d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f16954e;

    public a(String str, m<PointF, PointF> mVar, f fVar, boolean z10, boolean z11) {
        this.f16950a = str;
        this.f16951b = mVar;
        this.f16952c = fVar;
        this.f16953d = z10;
        this.f16954e = z11;
    }

    public c a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new com.airbnb.lottie.animation.content.f(lottieDrawable, aVar, this);
    }

    public String b() {
        return this.f16950a;
    }

    public m<PointF, PointF> c() {
        return this.f16951b;
    }

    public f d() {
        return this.f16952c;
    }

    public boolean e() {
        return this.f16954e;
    }

    public boolean f() {
        return this.f16953d;
    }
}
