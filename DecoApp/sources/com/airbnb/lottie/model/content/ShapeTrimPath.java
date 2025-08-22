package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.t;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.layer.a;

public class ShapeTrimPath implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16944a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f16945b;

    /* renamed from: c  reason: collision with root package name */
    private final b f16946c;

    /* renamed from: d  reason: collision with root package name */
    private final b f16947d;

    /* renamed from: e  reason: collision with root package name */
    private final b f16948e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f16949f;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public ShapeTrimPath(String str, Type type, b bVar, b bVar2, b bVar3, boolean z10) {
        this.f16944a = str;
        this.f16945b = type;
        this.f16946c = bVar;
        this.f16947d = bVar2;
        this.f16948e = bVar3;
        this.f16949f = z10;
    }

    public c a(LottieDrawable lottieDrawable, a aVar) {
        return new t(aVar, this);
    }

    public b b() {
        return this.f16947d;
    }

    public String c() {
        return this.f16944a;
    }

    public b d() {
        return this.f16948e;
    }

    public b e() {
        return this.f16946c;
    }

    public Type f() {
        return this.f16945b;
    }

    public boolean g() {
        return this.f16949f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f16946c + ", end: " + this.f16947d + ", offset: " + this.f16948e + "}";
    }
}
