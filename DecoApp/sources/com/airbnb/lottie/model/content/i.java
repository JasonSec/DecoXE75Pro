package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.g;
import com.airbnb.lottie.model.animatable.a;
import com.airbnb.lottie.model.animatable.d;

public class i implements b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f16993a;

    /* renamed from: b  reason: collision with root package name */
    private final Path.FillType f16994b;

    /* renamed from: c  reason: collision with root package name */
    private final String f16995c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final a f16996d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final d f16997e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f16998f;

    public i(String str, boolean z10, Path.FillType fillType, @Nullable a aVar, @Nullable d dVar, boolean z11) {
        this.f16995c = str;
        this.f16993a = z10;
        this.f16994b = fillType;
        this.f16996d = aVar;
        this.f16997e = dVar;
        this.f16998f = z11;
    }

    public c a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new g(lottieDrawable, aVar, this);
    }

    @Nullable
    public a b() {
        return this.f16996d;
    }

    public Path.FillType c() {
        return this.f16994b;
    }

    public String d() {
        return this.f16995c;
    }

    @Nullable
    public d e() {
        return this.f16997e;
    }

    public boolean f() {
        return this.f16998f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f16993a + '}';
    }
}
