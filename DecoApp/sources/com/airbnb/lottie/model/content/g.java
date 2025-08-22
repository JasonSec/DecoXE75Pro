package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.q;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.layer.a;

public class g implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16985a;

    /* renamed from: b  reason: collision with root package name */
    private final b f16986b;

    /* renamed from: c  reason: collision with root package name */
    private final b f16987c;

    /* renamed from: d  reason: collision with root package name */
    private final l f16988d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f16989e;

    public g(String str, b bVar, b bVar2, l lVar, boolean z10) {
        this.f16985a = str;
        this.f16986b = bVar;
        this.f16987c = bVar2;
        this.f16988d = lVar;
        this.f16989e = z10;
    }

    @Nullable
    public c a(LottieDrawable lottieDrawable, a aVar) {
        return new q(lottieDrawable, aVar, this);
    }

    public b b() {
        return this.f16986b;
    }

    public String c() {
        return this.f16985a;
    }

    public b d() {
        return this.f16987c;
    }

    public l e() {
        return this.f16988d;
    }

    public boolean f() {
        return this.f16989e;
    }
}
