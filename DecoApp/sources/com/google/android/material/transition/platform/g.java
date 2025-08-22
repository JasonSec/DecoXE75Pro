package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
class g {

    /* renamed from: a  reason: collision with root package name */
    private static final f f25719a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final f f25720b = new b();

    class a implements f {
        a() {
        }

        public h a(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            float o10 = t.o(f13, f15, f11, f12, f10, true);
            float f17 = o10 / f13;
            float f18 = o10 / f15;
            return new h(f17, f18, o10, f14 * f17, o10, f16 * f18);
        }

        public boolean b(h hVar) {
            return hVar.f25724d > hVar.f25726f;
        }

        public void c(RectF rectF, float f10, h hVar) {
            rectF.bottom -= Math.abs(hVar.f25726f - hVar.f25724d) * f10;
        }
    }

    class b implements f {
        b() {
        }

        public h a(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            float o10 = t.o(f14, f16, f11, f12, f10, true);
            float f17 = o10 / f14;
            float f18 = o10 / f16;
            return new h(f17, f18, f13 * f17, o10, f15 * f18, o10);
        }

        public boolean b(h hVar) {
            return hVar.f25723c > hVar.f25725e;
        }

        public void c(RectF rectF, float f10, h hVar) {
            float abs = (Math.abs(hVar.f25725e - hVar.f25723c) / 2.0f) * f10;
            rectF.left += abs;
            rectF.right -= abs;
        }
    }

    private g() {
    }

    static f a(int i10, boolean z10, RectF rectF, RectF rectF2) {
        if (i10 == 0) {
            return b(z10, rectF, rectF2) ? f25719a : f25720b;
        }
        if (i10 == 1) {
            return f25719a;
        }
        if (i10 == 2) {
            return f25720b;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i10);
    }

    private static boolean b(boolean z10, RectF rectF, RectF rectF2) {
        float width = rectF.width();
        float height = rectF.height();
        float width2 = rectF2.width();
        float height2 = rectF2.height();
        float f10 = (height2 * width) / width2;
        float f11 = (width2 * height) / width;
        if (z10) {
            if (f10 >= height) {
                return true;
            }
        } else if (f11 >= height2) {
            return true;
        }
        return false;
    }
}
