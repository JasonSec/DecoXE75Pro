package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.m;
import com.airbnb.lottie.animation.keyframe.o;
import com.airbnb.lottie.model.content.b;
import com.airbnb.lottie.model.layer.a;

public class l implements m, b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final e f16895a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final m<PointF, PointF> f16896b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final g f16897c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final b f16898d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final d f16899e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final b f16900f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final b f16901g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final b f16902h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final b f16903i;

    public l() {
        this((e) null, (m<PointF, PointF>) null, (g) null, (b) null, (d) null, (b) null, (b) null, (b) null, (b) null);
    }

    public l(@Nullable e eVar, @Nullable m<PointF, PointF> mVar, @Nullable g gVar, @Nullable b bVar, @Nullable d dVar, @Nullable b bVar2, @Nullable b bVar3, @Nullable b bVar4, @Nullable b bVar5) {
        this.f16895a = eVar;
        this.f16896b = mVar;
        this.f16897c = gVar;
        this.f16898d = bVar;
        this.f16899e = dVar;
        this.f16902h = bVar2;
        this.f16903i = bVar3;
        this.f16900f = bVar4;
        this.f16901g = bVar5;
    }

    @Nullable
    public c a(LottieDrawable lottieDrawable, a aVar) {
        return null;
    }

    public o b() {
        return new o(this);
    }

    @Nullable
    public e c() {
        return this.f16895a;
    }

    @Nullable
    public b d() {
        return this.f16903i;
    }

    @Nullable
    public d e() {
        return this.f16899e;
    }

    @Nullable
    public m<PointF, PointF> f() {
        return this.f16896b;
    }

    @Nullable
    public b g() {
        return this.f16898d;
    }

    @Nullable
    public g h() {
        return this.f16897c;
    }

    @Nullable
    public b i() {
        return this.f16900f;
    }

    @Nullable
    public b j() {
        return this.f16901g;
    }

    @Nullable
    public b k() {
        return this.f16902h;
    }
}
