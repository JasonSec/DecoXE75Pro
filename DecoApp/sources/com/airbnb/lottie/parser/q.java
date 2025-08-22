package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.m;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.view.animation.b;
import com.airbnb.lottie.f;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.utils.j;
import com.airbnb.lottie.value.a;
import java.io.IOException;
import java.lang.ref.WeakReference;

class q {

    /* renamed from: a  reason: collision with root package name */
    private static final float f17182a = 100.0f;

    /* renamed from: b  reason: collision with root package name */
    private static final Interpolator f17183b = new LinearInterpolator();

    /* renamed from: c  reason: collision with root package name */
    private static m<WeakReference<Interpolator>> f17184c;

    /* renamed from: d  reason: collision with root package name */
    static JsonReader.a f17185d = JsonReader.a.a("t", "s", "e", "o", "i", "h", v.h.f6268d, "ti");

    q() {
    }

    @Nullable
    private static WeakReference<Interpolator> a(int i10) {
        WeakReference<Interpolator> i11;
        synchronized (q.class) {
            i11 = e().i(i10);
        }
        return i11;
    }

    static <T> a<T> b(JsonReader jsonReader, f fVar, float f10, k0<T> k0Var, boolean z10) throws IOException {
        return z10 ? c(fVar, jsonReader, f10, k0Var) : d(jsonReader, f10, k0Var);
    }

    private static <T> a<T> c(f fVar, JsonReader jsonReader, float f10, k0<T> k0Var) throws IOException {
        Interpolator interpolator;
        T t10;
        Interpolator interpolator2;
        JsonReader jsonReader2 = jsonReader;
        float f11 = f10;
        k0<T> k0Var2 = k0Var;
        jsonReader.e();
        Interpolator interpolator3 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        T t11 = null;
        T t12 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        float f12 = 0.0f;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (jsonReader.j()) {
                    switch (jsonReader2.B(f17185d)) {
                        case 0:
                            f12 = (float) jsonReader.m();
                            break;
                        case 1:
                            t12 = k0Var2.a(jsonReader2, f11);
                            break;
                        case 2:
                            t11 = k0Var2.a(jsonReader2, f11);
                            break;
                        case 3:
                            pointF = p.e(jsonReader, f10);
                            break;
                        case 4:
                            pointF2 = p.e(jsonReader, f10);
                            break;
                        case 5:
                            if (jsonReader.q() == 1) {
                                z10 = true;
                                break;
                            }
                        case 6:
                            pointF4 = p.e(jsonReader, f10);
                            break;
                        case 7:
                            pointF3 = p.e(jsonReader, f10);
                            break;
                        default:
                            jsonReader.D();
                            break;
                    }
                } else {
                    jsonReader.h();
                    if (z10) {
                        interpolator = f17183b;
                        t10 = t12;
                    } else {
                        if (pointF == null || pointF2 == null) {
                            interpolator = f17183b;
                        } else {
                            float f13 = -f11;
                            pointF.x = i.b(pointF.x, f13, f11);
                            pointF.y = i.b(pointF.y, -100.0f, f17182a);
                            pointF2.x = i.b(pointF2.x, f13, f11);
                            float b10 = i.b(pointF2.y, -100.0f, f17182a);
                            pointF2.y = b10;
                            int i10 = j.i(pointF.x, pointF.y, pointF2.x, b10);
                            WeakReference<Interpolator> a10 = a(i10);
                            if (a10 != null) {
                                interpolator3 = a10.get();
                            }
                            if (a10 == null || interpolator3 == null) {
                                pointF.x /= f11;
                                pointF.y /= f11;
                                float f14 = pointF2.x / f11;
                                pointF2.x = f14;
                                float f15 = pointF2.y / f11;
                                pointF2.y = f15;
                                try {
                                    interpolator2 = b.b(pointF.x, pointF.y, f14, f15);
                                } catch (IllegalArgumentException e10) {
                                    interpolator2 = e10.getMessage().equals("The Path cannot loop back on itself.") ? b.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
                                }
                                interpolator3 = interpolator2;
                                try {
                                    f(i10, new WeakReference(interpolator3));
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                }
                            }
                            interpolator = interpolator3;
                        }
                        t10 = t11;
                    }
                    a aVar = new a(fVar, t12, t10, interpolator, f12, (Float) null);
                    aVar.f17240m = pointF4;
                    aVar.f17241n = pointF3;
                    return aVar;
                }
            }
        }
    }

    private static <T> a<T> d(JsonReader jsonReader, float f10, k0<T> k0Var) throws IOException {
        return new a<>(k0Var.a(jsonReader, f10));
    }

    private static m<WeakReference<Interpolator>> e() {
        if (f17184c == null) {
            f17184c = new m<>();
        }
        return f17184c;
    }

    private static void f(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f17184c.p(i10, weakReference);
        }
    }
}
