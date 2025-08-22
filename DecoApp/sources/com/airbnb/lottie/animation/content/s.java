package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.b;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.a;
import com.airbnb.lottie.value.j;

public class s extends a {

    /* renamed from: o  reason: collision with root package name */
    private final a f16722o;

    /* renamed from: p  reason: collision with root package name */
    private final String f16723p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f16724q;

    /* renamed from: r  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Integer, Integer> f16725r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> f16726s;

    public s(LottieDrawable lottieDrawable, a aVar, ShapeStroke shapeStroke) {
        super(lottieDrawable, aVar, shapeStroke.b().toPaintCap(), shapeStroke.e().toPaintJoin(), shapeStroke.g(), shapeStroke.i(), shapeStroke.j(), shapeStroke.f(), shapeStroke.d());
        this.f16722o = aVar;
        this.f16723p = shapeStroke.h();
        this.f16724q = shapeStroke.k();
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> a10 = shapeStroke.c().a();
        this.f16725r = a10;
        a10.a(this);
        aVar.i(a10);
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        super.c(t10, jVar);
        if (t10 == l.f16836b) {
            this.f16725r.m(jVar);
        } else if (t10 == l.C) {
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f16726s;
            if (aVar != null) {
                this.f16722o.C(aVar);
            }
            if (jVar == null) {
                this.f16726s = null;
                return;
            }
            p pVar = new p(jVar);
            this.f16726s = pVar;
            pVar.a(this);
            this.f16722o.i(this.f16725r);
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f16724q) {
            this.f16601i.setColor(((b) this.f16725r).o());
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f16726s;
            if (aVar != null) {
                this.f16601i.setColorFilter(aVar.h());
            }
            super.g(canvas, matrix, i10);
        }
    }

    public String getName() {
        return this.f16723p;
    }
}
