package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.o;
import com.airbnb.lottie.model.animatable.b;
import com.airbnb.lottie.model.animatable.m;
import com.airbnb.lottie.model.layer.a;

public class PolystarShape implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16922a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f16923b;

    /* renamed from: c  reason: collision with root package name */
    private final b f16924c;

    /* renamed from: d  reason: collision with root package name */
    private final m<PointF, PointF> f16925d;

    /* renamed from: e  reason: collision with root package name */
    private final b f16926e;

    /* renamed from: f  reason: collision with root package name */
    private final b f16927f;

    /* renamed from: g  reason: collision with root package name */
    private final b f16928g;

    /* renamed from: h  reason: collision with root package name */
    private final b f16929h;

    /* renamed from: i  reason: collision with root package name */
    private final b f16930i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f16931j;

    public enum Type {
        STAR(1),
        POLYGON(2);
        
        private final int value;

        private Type(int i10) {
            this.value = i10;
        }

        public static Type forValue(int i10) {
            for (Type type : values()) {
                if (type.value == i10) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, b bVar, m<PointF, PointF> mVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, boolean z10) {
        this.f16922a = str;
        this.f16923b = type;
        this.f16924c = bVar;
        this.f16925d = mVar;
        this.f16926e = bVar2;
        this.f16927f = bVar3;
        this.f16928g = bVar4;
        this.f16929h = bVar5;
        this.f16930i = bVar6;
        this.f16931j = z10;
    }

    public c a(LottieDrawable lottieDrawable, a aVar) {
        return new o(lottieDrawable, aVar, this);
    }

    public b b() {
        return this.f16927f;
    }

    public b c() {
        return this.f16929h;
    }

    public String d() {
        return this.f16922a;
    }

    public b e() {
        return this.f16928g;
    }

    public b f() {
        return this.f16930i;
    }

    public b g() {
        return this.f16924c;
    }

    public m<PointF, PointF> h() {
        return this.f16925d;
    }

    public b i() {
        return this.f16926e;
    }

    public Type j() {
        return this.f16923b;
    }

    public boolean k() {
        return this.f16931j;
    }
}
