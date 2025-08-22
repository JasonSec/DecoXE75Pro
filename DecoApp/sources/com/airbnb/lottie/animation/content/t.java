package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

public class t implements c, a.b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16727a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f16728b;

    /* renamed from: c  reason: collision with root package name */
    private final List<a.b> f16729c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final ShapeTrimPath.Type f16730d;

    /* renamed from: e  reason: collision with root package name */
    private final a<?, Float> f16731e;

    /* renamed from: f  reason: collision with root package name */
    private final a<?, Float> f16732f;

    /* renamed from: g  reason: collision with root package name */
    private final a<?, Float> f16733g;

    public t(com.airbnb.lottie.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        this.f16727a = shapeTrimPath.c();
        this.f16728b = shapeTrimPath.g();
        this.f16730d = shapeTrimPath.f();
        a<Float, Float> a10 = shapeTrimPath.e().a();
        this.f16731e = a10;
        a<Float, Float> a11 = shapeTrimPath.b().a();
        this.f16732f = a11;
        a<Float, Float> a12 = shapeTrimPath.d().a();
        this.f16733g = a12;
        aVar.i(a10);
        aVar.i(a11);
        aVar.i(a12);
        a10.a(this);
        a11.a(this);
        a12.a(this);
    }

    public void a() {
        for (int i10 = 0; i10 < this.f16729c.size(); i10++) {
            this.f16729c.get(i10).a();
        }
    }

    public void b(List<c> list, List<c> list2) {
    }

    /* access modifiers changed from: package-private */
    public void c(a.b bVar) {
        this.f16729c.add(bVar);
    }

    public a<?, Float> d() {
        return this.f16732f;
    }

    public a<?, Float> f() {
        return this.f16733g;
    }

    public String getName() {
        return this.f16727a;
    }

    public a<?, Float> h() {
        return this.f16731e;
    }

    /* access modifiers changed from: package-private */
    public ShapeTrimPath.Type i() {
        return this.f16730d;
    }

    public boolean j() {
        return this.f16728b;
    }
}
