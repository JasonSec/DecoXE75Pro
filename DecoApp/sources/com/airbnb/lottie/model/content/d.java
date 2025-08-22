package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.h;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.c;
import com.airbnb.lottie.model.animatable.f;
import com.airbnb.lottie.model.layer.a;

public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private final GradientType f16957a;

    /* renamed from: b  reason: collision with root package name */
    private final Path.FillType f16958b;

    /* renamed from: c  reason: collision with root package name */
    private final c f16959c;

    /* renamed from: d  reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.d f16960d;

    /* renamed from: e  reason: collision with root package name */
    private final f f16961e;

    /* renamed from: f  reason: collision with root package name */
    private final f f16962f;

    /* renamed from: g  reason: collision with root package name */
    private final String f16963g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final b f16964h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final b f16965i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f16966j;

    public d(String str, GradientType gradientType, Path.FillType fillType, c cVar, com.airbnb.lottie.model.animatable.d dVar, f fVar, f fVar2, b bVar, b bVar2, boolean z10) {
        this.f16957a = gradientType;
        this.f16958b = fillType;
        this.f16959c = cVar;
        this.f16960d = dVar;
        this.f16961e = fVar;
        this.f16962f = fVar2;
        this.f16963g = str;
        this.f16964h = bVar;
        this.f16965i = bVar2;
        this.f16966j = z10;
    }

    public com.airbnb.lottie.animation.content.c a(LottieDrawable lottieDrawable, a aVar) {
        return new h(lottieDrawable, aVar, this);
    }

    public f b() {
        return this.f16962f;
    }

    public Path.FillType c() {
        return this.f16958b;
    }

    public c d() {
        return this.f16959c;
    }

    public GradientType e() {
        return this.f16957a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public b f() {
        return this.f16965i;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public b g() {
        return this.f16964h;
    }

    public String h() {
        return this.f16963g;
    }

    public com.airbnb.lottie.model.animatable.d i() {
        return this.f16960d;
    }

    public f j() {
        return this.f16961e;
    }

    public boolean k() {
        return this.f16966j;
    }
}
