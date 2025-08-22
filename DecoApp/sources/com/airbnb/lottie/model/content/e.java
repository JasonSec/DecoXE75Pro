package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.i;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.c;
import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.animatable.f;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.a;
import java.util.List;

public class e implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16967a;

    /* renamed from: b  reason: collision with root package name */
    private final GradientType f16968b;

    /* renamed from: c  reason: collision with root package name */
    private final c f16969c;

    /* renamed from: d  reason: collision with root package name */
    private final d f16970d;

    /* renamed from: e  reason: collision with root package name */
    private final f f16971e;

    /* renamed from: f  reason: collision with root package name */
    private final f f16972f;

    /* renamed from: g  reason: collision with root package name */
    private final b f16973g;

    /* renamed from: h  reason: collision with root package name */
    private final ShapeStroke.LineCapType f16974h;

    /* renamed from: i  reason: collision with root package name */
    private final ShapeStroke.LineJoinType f16975i;

    /* renamed from: j  reason: collision with root package name */
    private final float f16976j;

    /* renamed from: k  reason: collision with root package name */
    private final List<b> f16977k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final b f16978l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f16979m;

    public e(String str, GradientType gradientType, c cVar, d dVar, f fVar, f fVar2, b bVar, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f10, List<b> list, @Nullable b bVar2, boolean z10) {
        this.f16967a = str;
        this.f16968b = gradientType;
        this.f16969c = cVar;
        this.f16970d = dVar;
        this.f16971e = fVar;
        this.f16972f = fVar2;
        this.f16973g = bVar;
        this.f16974h = lineCapType;
        this.f16975i = lineJoinType;
        this.f16976j = f10;
        this.f16977k = list;
        this.f16978l = bVar2;
        this.f16979m = z10;
    }

    public com.airbnb.lottie.animation.content.c a(LottieDrawable lottieDrawable, a aVar) {
        return new i(lottieDrawable, aVar, this);
    }

    public ShapeStroke.LineCapType b() {
        return this.f16974h;
    }

    @Nullable
    public b c() {
        return this.f16978l;
    }

    public f d() {
        return this.f16972f;
    }

    public c e() {
        return this.f16969c;
    }

    public GradientType f() {
        return this.f16968b;
    }

    public ShapeStroke.LineJoinType g() {
        return this.f16975i;
    }

    public List<b> h() {
        return this.f16977k;
    }

    public float i() {
        return this.f16976j;
    }

    public String j() {
        return this.f16967a;
    }

    public d k() {
        return this.f16970d;
    }

    public f l() {
        return this.f16971e;
    }

    public b m() {
        return this.f16973g;
    }

    public boolean n() {
        return this.f16979m;
    }
}
